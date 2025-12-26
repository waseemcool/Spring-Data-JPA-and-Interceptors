package com.kss.learn.jobapplicationmanagementsystem.controller;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import com.kss.learn.jobapplicationmanagementsystem.entity.Job;
import com.kss.learn.jobapplicationmanagementsystem.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping("/saveJob")
    public ResponseEntity<Job> saveJob(@RequestBody Job job) {
        Job jobSaved = jobService.saveJob(job);
        return ResponseEntity.ok(jobSaved);
    }

    @GetMapping("/getAllJobs")
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/getJobById/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PostMapping("/addJobToApplicant")
    public ResponseEntity<Applicant> addJobToApplicant(@RequestParam Long applicantId, @RequestParam Long jobId) {
        Applicant jobAddedToApplicant = jobService.addJobToApplicant(applicantId, jobId);
        return ResponseEntity.ok(jobAddedToApplicant);
    }

}