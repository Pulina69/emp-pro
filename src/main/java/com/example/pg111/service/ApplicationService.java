package com.example.pg111.service;

import com.example.pg111.model.Application;
import com.example.pg111.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    
    @PersistenceContext
    private EntityManager entityManager;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application addApplication(Application application) {
        return applicationRepository.save(application);
    }

    @Transactional
    public void deleteApplication(Integer id) {
        // Delete related records first to avoid foreign key constraint violations
        entityManager.createNativeQuery("DELETE FROM interviews WHERE application_id = ?")
            .setParameter(1, id)
            .executeUpdate();
        
        entityManager.createNativeQuery("DELETE FROM offers WHERE application_id = ?")
            .setParameter(1, id)
            .executeUpdate();
        
        entityManager.createNativeQuery("DELETE FROM onboarding_plans WHERE application_id = ?")
            .setParameter(1, id)
            .executeUpdate();
        
        // Now delete the application
        applicationRepository.deleteById(id);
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
