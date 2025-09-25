package com.example.pg111.service;

import com.example.pg111.model.Job;
import com.example.pg111.repository.JobRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    public void closeJob(String id) {
        Job job = jobRepository.findById(id).orElseThrow();
        // You may want to add a status field to Job for real closure; for now, just delete:
        jobRepository.delete(job);
    }
}
