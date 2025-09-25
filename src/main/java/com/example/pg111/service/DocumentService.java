package com.example.pg111.service;

import com.example.pg111.model.Document;
import com.example.pg111.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DocumentService {
    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Document addDocument(Document document) {
        return documentRepository.save(document);
    }
}
