package com.example.pg111.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.sql.*;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class BackupService {

    private final DataSource dataSource;
    private final Environment env;
    private final Path backupDir;

    public record BackupFile(String name, long sizeBytes, String createdAt) {}

    public BackupService(DataSource dataSource,
                         Environment env,
                         @Value("${backup.dir:C:\\ems-backups}") String backupDir) throws IOException {
        this.dataSource = dataSource;
        this.env = env;
        Path dir = Paths.get(backupDir);
        if (!dir.isAbsolute()) {
            // Resolve relative to project root
            String projectRoot = System.getProperty("user.dir");
            dir = Paths.get(projectRoot, backupDir);
        }
        this.backupDir = dir;
        if (!Files.exists(this.backupDir)) {
            Files.createDirectories(this.backupDir);
        }
    }

    public Map<String, Object> createBackup() throws Exception {
        String dbName = getCurrentDatabaseName();
        String timestamp = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss").format(java.time.LocalDateTime.now());
        Path target = backupDir.resolve(dbName + "_" + timestamp + ".bak");

        String sql = "BACKUP DATABASE [" + dbName + "] TO DISK = N'" + escapePath(target.toString())
                + "' WITH INIT, COMPRESSION, STATS = 5";

        try (Connection con = getMasterConnection(); Statement st = con.createStatement()) {
            st.execute(sql);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("database", dbName);
        result.put("file", target.getFileName().toString());
        result.put("path", target.toString());
        result.put("createdAt", DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(java.time.LocalDateTime.now()));
        return result;
    }

    public Map<String, Object> createCsvBackup() throws Exception {
        Logger log = LoggerFactory.getLogger(BackupService.class);
        String dbName = getCurrentDatabaseName();
        String timestamp = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss").format(java.time.LocalDateTime.now());
        Path target = backupDir.resolve("csv_" + dbName + "_" + timestamp + ".zip");

        int tableCount = 0;
        List<String> errors = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             Statement st = con.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
             OutputStream fos = Files.newOutputStream(target);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            List<String> tables = listUserTables(con);
            if (tables.isEmpty()) {
                throw new IllegalStateException("No tables found to backup.");
            }
            for (String table : tables) {
                log.info("Backing up table: {}", table);
                try {
                    ZipEntry entry = new ZipEntry(table + ".csv");
                    zos.putNextEntry(entry);
                    OutputStreamWriter osw = new OutputStreamWriter(zos, java.nio.charset.StandardCharsets.UTF_8);
                    BufferedWriter writer = new BufferedWriter(osw);
                    exportTableToCsv(st, table, writer);
                    writer.flush();
                    // Do not close writer/osw, just flush, as it would close the zip stream
                    zos.closeEntry();
                    tableCount++;
                } catch (Exception ex) {
                    log.error("Failed to backup table {}: {}", table, ex.getMessage(), ex);
                    errors.add(table + ": " + ex.getMessage());
                }
            }
        }

        if (tableCount == 0) {
            Files.deleteIfExists(target);
            throw new IllegalStateException("No tables were backed up. Errors: " + errors);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("database", dbName);
        result.put("file", target.getFileName().toString());
        result.put("path", target.toString());
        result.put("createdAt", DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(java.time.LocalDateTime.now()));
        result.put("tablesBackedUp", tableCount);
        if (!errors.isEmpty()) result.put("errors", errors);
        return result;
    }

    public List<BackupFile> listBackups() throws IOException {
        Logger log = LoggerFactory.getLogger(BackupService.class);
        log.info("Listing backups in directory: {}", backupDir);
        if (!Files.exists(backupDir)) {
            log.warn("Backup directory does not exist: {}", backupDir);
            return List.of();
        }
        List<BackupFile> files = new ArrayList<>();
        try (DirectoryStream<Path> dsBak = Files.newDirectoryStream(backupDir, "*.bak")) {
            for (Path p : dsBak) {
                log.info("Found .bak: {}", p);
                files.add(toBackupFile(p));
            }
        }
        try (DirectoryStream<Path> dsZip = Files.newDirectoryStream(backupDir, "*.zip")) {
            for (Path p : dsZip) {
                log.info("Found .zip: {}", p);
                files.add(toBackupFile(p));
            }
        }
        log.info("Total backups found: {}", files.size());
        return files.stream()
                .sorted(Comparator.comparing(BackupFile::name).reversed())
                .collect(Collectors.toList());
    }

    public Map<String, Object> restoreBackup(String fileName) throws Exception {
        Path file = resolveBackupPath(fileName);

        String lower = fileName.toLowerCase(Locale.ROOT);
        if (lower.endsWith(".bak")) {
            return restoreBak(file);
        } else if (lower.endsWith(".zip")) {
            return restoreCsvZip(file);
        } else {
            throw new IllegalArgumentException("Unsupported backup type");
        }
    }

    public Path resolveBackupPath(String fileName) throws IOException {
        Path file = backupDir.resolve(fileName).normalize();
        if (!file.getParent().equals(backupDir) || !Files.exists(file)) {
            throw new IllegalArgumentException("Invalid backup file");
        }
        return file;
    }

    private String getCurrentDatabaseName() throws SQLException {
        try (Connection c = dataSource.getConnection(); Statement s = c.createStatement(); ResultSet rs = s.executeQuery("SELECT DB_NAME()")) {
            rs.next();
            return rs.getString(1);
        }
    }

    private Connection getMasterConnection() throws SQLException {
        String url = Objects.requireNonNull(env.getProperty("spring.datasource.url"), "spring.datasource.url is required");
        String user = env.getProperty("spring.datasource.username");
        String pass = env.getProperty("spring.datasource.password");

        String masterUrl;
        if (url.toLowerCase(Locale.ROOT).contains("databasename=")) {
            masterUrl = url.replaceAll("(?i)databaseName=[^;]*", "databaseName=master");
        } else if (url.contains(";")) {
            masterUrl = url + ";databaseName=master";
        } else {
            masterUrl = url + ";databaseName=master";
        }
        return DriverManager.getConnection(masterUrl, user, pass);
    }

    private static String escapePath(String p) {
        return p.replace("\\", "\\\\");
    }

    private BackupFile toBackupFile(Path p) throws IOException {
        BasicFileAttributes a = Files.readAttributes(p, BasicFileAttributes.class);
        String created = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                .format(a.creationTime().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        return new BackupFile(p.getFileName().toString(), Files.size(p), created);
    }

    private List<String> listUserTables(Connection con) throws SQLException {
        List<String> tables = new ArrayList<>();
        // Limit to dbo schema and exclude system tables
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT TABLE_SCHEMA, TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_TYPE='BASE TABLE' AND TABLE_SCHEMA='dbo'")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String schema = rs.getString(1);
                    String name = rs.getString(2);
                    tables.add(schema + "." + name);
                }
            }
        }
        return tables;
    }

    private void exportTableToCsv(Statement st, String table, Writer writer) throws SQLException, IOException {
        try (ResultSet rs = st.executeQuery("SELECT * FROM " + table)) {
            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();
            // Header
            for (int i = 1; i <= cols; i++) {
                if (i > 1) writer.write(",");
                writer.write(escapeCsv(md.getColumnName(i)));
            }
            writer.write("\n");
            // Rows
            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    if (i > 1) writer.write(",");
                    Object v = rs.getObject(i);
                    writer.write(escapeCsv(v));
                }
                writer.write("\n");
            }
            writer.flush();
        }
    }

    private String escapeCsv(Object value) {
    if (value == null) return ""; // empty for NULL
    String s = String.valueOf(value);
    boolean needQuote = s.contains(",") || s.contains("\n") || s.contains("\r") || s.contains("\"");
    String escaped = s.replace("\"", "\"\"");
    return needQuote ? "\"" + escaped + "\"" : escaped;
    }

    private Map<String, Object> restoreBak(Path file) throws Exception {
        String dbName = getCurrentDatabaseName();
        try (Connection con = getMasterConnection(); Statement st = con.createStatement()) {
            st.execute("ALTER DATABASE [" + dbName + "] SET SINGLE_USER WITH ROLLBACK IMMEDIATE");
            st.execute("RESTORE DATABASE [" + dbName + "] FROM DISK = N'" + escapePath(file.toString())
                    + "' WITH REPLACE, STATS = 5");
        } finally {
            try (Connection con2 = getMasterConnection(); Statement st2 = con2.createStatement()) {
                st2.execute("ALTER DATABASE [" + dbName + "] SET MULTI_USER");
            } catch (SQLException ignore) { }
        }
        Map<String, Object> result = new HashMap<>();
        result.put("database", dbName);
        result.put("file", file.getFileName().toString());
        result.put("restoredAt", DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(java.time.LocalDateTime.now()));
        return result;
    }

    private Map<String, Object> restoreCsvZip(Path zipFile) throws Exception {
        String dbName = getCurrentDatabaseName();
        Path tempDir = Files.createTempDirectory("ems-csv-restore-");
        try {
            // Unzip
            try (InputStream fis = Files.newInputStream(zipFile); ZipInputStream zis = new ZipInputStream(fis)) {
                ZipEntry e;
                while ((e = zis.getNextEntry()) != null) {
                    if (e.isDirectory()) { zis.closeEntry(); continue; }
                    Path out = tempDir.resolve(e.getName()).normalize();
                    Files.createDirectories(out.getParent());
                    try (OutputStream os = Files.newOutputStream(out)) {
                        zis.transferTo(os);
                    }
                    zis.closeEntry();
                }
            }

            try (Connection con = dataSource.getConnection()) {
                con.setAutoCommit(false);
                // Disable constraints
                disableAllConstraints(con);

                // Import each CSV
                try (DirectoryStream<Path> ds = Files.newDirectoryStream(tempDir, "*.csv")) {
                    for (Path csv : ds) {
                        String table = csv.getFileName().toString().replaceFirst("\\.csv$", "");
                        if (!table.contains(".")) {
                            table = "dbo." + table; // assume dbo
                        }
                        importCsvIntoTable(con, csv, table);
                    }
                }

                // Re-enable constraints
                enableAllConstraints(con);
                con.commit();
            }

            Map<String, Object> result = new HashMap<>();
            result.put("database", dbName);
            result.put("file", zipFile.getFileName().toString());
            result.put("restoredAt", DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(java.time.LocalDateTime.now()));
            return result;
        } finally {
            // Cleanup temp
            try (var paths = Files.walk(tempDir)) {
                paths.sorted(Comparator.reverseOrder()).forEach(p -> {
                    try { Files.deleteIfExists(p); } catch (IOException ignore) {}
                });
            } catch (IOException ignore) {}
        }
    }

    private void disableAllConstraints(Connection con) throws SQLException {
        List<String> tables = listUserTables(con);
        try (Statement st = con.createStatement()) {
            for (String t : tables) {
                st.addBatch("ALTER TABLE " + t + " NOCHECK CONSTRAINT ALL");
            }
            st.executeBatch();
        }
    }

    private void enableAllConstraints(Connection con) throws SQLException {
        List<String> tables = listUserTables(con);
        try (Statement st = con.createStatement()) {
            for (String t : tables) {
                st.addBatch("ALTER TABLE " + t + " WITH CHECK CHECK CONSTRAINT ALL");
            }
            st.executeBatch();
        }
    }

    private boolean tableHasIdentity(Connection con, String schema, String name) throws SQLException {
        String sql = "SELECT COUNT(*) FROM sys.identity_columns ic " +
                "JOIN sys.objects o ON ic.object_id = o.object_id " +
                "JOIN sys.schemas s ON o.schema_id = s.schema_id " +
                "WHERE s.name = ? AND o.name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, schema);
            ps.setString(2, name);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    private void importCsvIntoTable(Connection con, Path csv, String table) throws SQLException, IOException {
        // Read CSV header
        List<String> lines = Files.readAllLines(csv, java.nio.charset.StandardCharsets.UTF_8);
        if (lines.isEmpty()) return;
        String[] headers = parseCsvLine(lines.get(0));
        String schema = table.contains(".") ? table.substring(0, table.indexOf('.')) : "dbo";
        String name = table.contains(".") ? table.substring(table.indexOf('.') + 1) : table;

        // Clear table
        try (Statement st = con.createStatement()) {
            st.executeUpdate("DELETE FROM " + table);
        }

        boolean hasIdentity = tableHasIdentity(con, schema, name);
        if (hasIdentity) {
            try (Statement st = con.createStatement()) {
                st.execute("SET IDENTITY_INSERT " + table + " ON");
            }
        }

        String placeholders = Arrays.stream(headers).map(h -> "?").collect(Collectors.joining(","));
        String cols = Arrays.stream(headers).map(h -> "[" + h + "]").collect(Collectors.joining(","));
        String sql = "INSERT INTO " + table + " (" + cols + ") VALUES (" + placeholders + ")";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            final int batchSize = 500;
            int count = 0;
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.isBlank()) continue;
                String[] values = parseCsvLine(line);
                for (int c = 0; c < headers.length; c++) {
                    Object v = c < values.length ? unescapeCsv(values[c]) : null;
                    if (v instanceof String && ((String) v).isEmpty()) v = null;
                    ps.setObject(c + 1, v);
                }
                ps.addBatch();
                if (++count % batchSize == 0) {
                    ps.executeBatch();
                }
            }
            ps.executeBatch();
        }

        if (hasIdentity) {
            try (Statement st = con.createStatement()) {
                st.execute("SET IDENTITY_INSERT " + table + " OFF");
            }
        }
    }

    private String[] parseCsvLine(String line) {
        List<String> out = new ArrayList<>();
        boolean inQuotes = false; StringBuilder sb = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (inQuotes) {
                if (ch == '"') {
                    // lookahead for escaped quote
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') { sb.append('"'); i++; }
                    else inQuotes = false;
                } else sb.append(ch);
            } else {
                if (ch == ',') { out.add(sb.toString()); sb.setLength(0); }
                else if (ch == '"') inQuotes = true;
                else sb.append(ch);
            }
        }
        out.add(sb.toString());
        return out.toArray(new String[0]);
    }

    private Object unescapeCsv(String s) {
        if (s == null) return null;
        // Values were already unescaped during parse; just return the string
        return s;
    }
}
