package com.example.pg111.service;

import com.example.pg111.model.Application;
import com.example.pg111.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application addApplication(Application application) {
        return applicationRepository.save(application);
    }

    public void shortlist(Integer id) {
        Application app = applicationRepository.findById(id).orElseThrow();
        app.setStatus("Shortlisted");
        applicationRepository.save(app);
    }

    public void reject(Integer id) {
        Application app = applicationRepository.findById(id).orElseThrow();
        app.setStatus("Rejected");
        applicationRepository.save(app);
    }
}
