package com.kss.learn.jobapplicationmanagementsystem.service;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import com.kss.learn.jobapplicationmanagementsystem.entity.Resume;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicantJpaRepo;
import com.kss.learn.jobapplicationmanagementsystem.repository.ResumeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ResumeService {

    @Autowired
    private ApplicantJpaRepo applicantJpaRepo;

    @Autowired
    private ResumeRepo resumeRepo;

    public Resume saveResume(Long applicantId, Resume resume) {
        Optional<Applicant> optionalApplicant = applicantJpaRepo.findById(applicantId);
        if (optionalApplicant.isPresent()) {
            Applicant applicant = optionalApplicant.get();
            resume.setApplicant(applicant);
            return resumeRepo.save(resume);
        }else {
            throw new RuntimeException("Applicant not found with id " + applicantId);
        }
    }
}