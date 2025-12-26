package com.kss.learn.jobapplicationmanagementsystem.service;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import com.kss.learn.jobapplicationmanagementsystem.entity.Job;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicantJpaRepo;
import com.kss.learn.jobapplicationmanagementsystem.repository.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepo jobRepo;

    @Autowired
    private ApplicantJpaRepo applicantJpaRepo;

    public Job saveJob(Job job) {
        return jobRepo.save(job);
    }

    public Applicant addJobToApplicant(Long applicantId, Long jobId) {
        Optional<Applicant> applicant = applicantJpaRepo.findById(applicantId);
        Optional<Job> job = jobRepo.findById(jobId);

        if (applicant.isPresent() && job.isPresent()) {
            applicant.get().getJobs().add(job.get());
            return applicantJpaRepo.save(applicant.get());
        }else {
            throw new IllegalArgumentException("Applicant or Job not found");
        }
    }

    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    public Job getJobById(Long id) {
        Optional<Job> job = jobRepo.findById(id);
        if (job.isPresent()) {
            return job.get();
        }else {
            throw new IllegalArgumentException("Job not found with id: " + id);
        }
    }
}