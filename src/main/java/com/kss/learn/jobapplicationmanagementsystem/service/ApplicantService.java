package com.kss.learn.jobapplicationmanagementsystem.service;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import com.kss.learn.jobapplicationmanagementsystem.entity.Application;
import com.kss.learn.jobapplicationmanagementsystem.entity.Resume;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicantCrudRepo;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicantJpaRepo;
import com.kss.learn.jobapplicationmanagementsystem.repository.ApplicantPagingAndSortingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicantService {

    @Autowired
    private ApplicantCrudRepo applicantCrudRepo;

    @Autowired
    private ApplicantPagingAndSortingRepo applicantPagingAndSortingRepo;

    @Autowired
    private ApplicantJpaRepo applicantJpaRepo;

    public List<Applicant> getAllApplicants() {
//        Iterable<Applicant> applicants = applicantCrudRepo.findAll();
//        List<Applicant> applicantList = new ArrayList<>();
//        applicants.forEach(applicantList::add);
//        return applicantList;

        //return applicantCrudRepo.findAll();

        return applicantJpaRepo.findAll();
    }

    public Applicant saveApplicant(Applicant applicant) {
        //return applicantCrudRepo.save(applicant);
        Resume resume = applicant.getResume();
        if (resume != null) {
            resume.setApplicant(applicant);
        }

        List<Application> applications = applicant.getApplications();
        if (applications != null) {
            for (Application application : applications){
                application.setApplicant(applicant);
            }
        }

        return applicantJpaRepo.save(applicant);
    }

    public Iterable<Applicant> getAllApplicantsWithPagination(int page, int size) {
        //return applicantPagingAndSortingRepo.findAll(PageRequest.of(page, size));
//        Iterable<Applicant> applicants = applicantPagingAndSortingRepo.findAll(PageRequest.of(page, size));
//        List<Applicant> applicantList = new ArrayList<>();
//        applicants.forEach(applicant -> applicantList.add(applicant));
//        return applicantList;

        //return applicantPagingAndSortingRepo.save();

        return applicantJpaRepo.findAll(PageRequest.of(page, size));
    }

    public List<Applicant> getApplicantsByStatus(String status) {
        //return applicantJpaRepo.findAllByStatus(status);
        return applicantJpaRepo.findApplicantsByStatusOrderByNameAsc(status);
    }

    public List<Applicant> getApplicantsByPartialName(String name){
        return applicantJpaRepo.findApplicantsByPartialName(name);
    }

}
