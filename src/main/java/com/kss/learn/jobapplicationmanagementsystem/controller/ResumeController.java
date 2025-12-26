package com.kss.learn.jobapplicationmanagementsystem.controller;

import com.kss.learn.jobapplicationmanagementsystem.entity.Resume;
import com.kss.learn.jobapplicationmanagementsystem.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/saveResume/{applicantId}")
    public ResponseEntity<Resume> saveResume(@PathVariable("applicantId") Long applicantId, @RequestBody Resume resume) {
        return ResponseEntity.ok(resumeService.saveResume(applicantId, resume));
    }
}