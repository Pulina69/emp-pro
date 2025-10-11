package com.example.pg111.service;

import com.example.pg111.model.Attendance;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.AttendanceRepository;
import com.example.pg111.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.*;
import java.time.*;

@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(AttendanceRepository attendanceRepository, EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    public List<Attendance> getAllAttendance() { return attendanceRepository.findAll(); }

    public List<Attendance> getAttendanceForDate(LocalDate day) { return attendanceRepository.findByDate(day); }

    public List<Attendance> getAttendanceWithAbsentFilled(LocalDate day, List<Employee> allEmployees) {
        Map<String, Attendance> map = new HashMap<>();
        for(Attendance a: attendanceRepository.findByDate(day)) {
            if(a.getEmployee()!=null) map.put(a.getEmployee().getId(), a);
        }
        List<Attendance> result = new ArrayList<>(map.values());
        for(Employee e: allEmployees){
            if(!map.containsKey(e.getId())){
                Attendance absent = new Attendance();
                absent.setEmployee(e);
                absent.setDate(day);
                absent.setStatus("Absent");
                result.add(absent);
            }
        }
        return result;
    }

    public String exportCsvForDate(LocalDate day) {
        List<Attendance> list = attendanceRepository.findByDate(day);
        StringBuilder sb = new StringBuilder();
        sb.append("EmployeeId,Name,Date,CheckIn,CheckOut,Status\n");
        for(Attendance a: list){
            String empId = a.getEmployee()!=null? a.getEmployee().getId():"";
            String name = a.getEmployee()!=null? (Optional.ofNullable(a.getEmployee().getFirstName()).orElse("")+" "+Optional.ofNullable(a.getEmployee().getLastName()).orElse("")).trim():"";
            sb.append(empId).append(',')
              .append(name).append(',')
              .append(a.getDate()).append(',')
              .append(a.getCheckInTime()==null?"":a.getCheckInTime()).append(',')
              .append(a.getCheckOutTime()==null?"":a.getCheckOutTime()).append(',')
              .append(a.getStatus()==null?"":a.getStatus())
              .append('\n');
        }
        return sb.toString();
    }

    public Attendance addAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public Attendance checkIn(String employeeId) {
        Employee emp = employeeRepository.findById(employeeId).orElse(null);
        if (emp == null) return null;
        Attendance attendance = new Attendance();
        attendance.setEmployee(emp);
        attendance.setDate(java.time.LocalDate.now());
        attendance.setCheckInTime(java.time.LocalTime.now());
        attendance.setStatus("Present");
        return attendanceRepository.save(attendance);
    }

    public Attendance checkOut(String employeeId) {
        Employee emp = employeeRepository.findById(employeeId).orElse(null);
        if (emp == null) return null;
        for (Attendance att : attendanceRepository.findAll()) {
            if (att.getEmployee() != null && att.getEmployee().getId().equals(employeeId) && att.getDate().equals(java.time.LocalDate.now())) {
                att.setCheckOutTime(java.time.LocalTime.now());
                return attendanceRepository.save(att);
            }
        }
        return null;
    }

    public Attendance getAttendanceById(Integer id) {
        return attendanceRepository.findById(id).orElse(null);
    }

    public Attendance updateAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public void deleteAttendance(Integer id) {
        attendanceRepository.deleteById(id);
    }
}
