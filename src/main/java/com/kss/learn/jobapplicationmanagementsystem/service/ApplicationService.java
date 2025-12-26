package com.kss.learn.jobapplicationmanagementsystem.service;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import com.kss.learn.jobapplicationmanagementsystem.entity.Application;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicantJpaRepo;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicantJpaRepo applicantJpaRepo;

    @Autowired
    private ApplicationRepo applicationRepo;

    public Application saveApplication(Long applicantId, Application application) {
        Optional<Applicant> optionalApplicant = applicantJpaRepo.findById(applicantId);
        if (optionalApplicant.isPresent()) {
            Applicant applicant = optionalApplicant.get();
            application.setApplicant(applicant);
            return applicationRepo.save(application);
        }else {
            throw new RuntimeException("Applicant not found with id " + applicantId);
        }
    }

}