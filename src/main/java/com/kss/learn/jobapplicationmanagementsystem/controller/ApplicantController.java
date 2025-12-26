package com.kss.learn.jobapplicationmanagementsystem.controller;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import com.kss.learn.jobapplicationmanagementsystem.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicant")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public List<Applicant> getAllApplicants() {
        return applicantService.getAllApplicants();
    }

    @PostMapping
    public Applicant saveApplicant(@RequestBody Applicant applicant) {
        System.out.println("Reached the Controller");
        return applicantService.saveApplicant(applicant);
    }

    @GetMapping("/pagination")
    public Iterable<Applicant> getApplicantsWithPagination(@RequestParam int page, @RequestParam int size) {
        return applicantService.getAllApplicantsWithPagination(page, size);
    }

    @GetMapping("/getApplicantsByStatus")
    public List<Applicant> getApplicantsByStatus(@RequestParam String status) {
        return applicantService.getApplicantsByStatus(status);
    }

    @GetMapping("/getApplicantsByName")
    public List<Applicant> getApplicantsByName(@RequestParam String name) {
        return applicantService.getApplicantsByPartialName(name);
    }

}