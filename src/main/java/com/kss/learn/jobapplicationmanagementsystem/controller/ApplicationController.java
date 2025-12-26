package com.kss.learn.jobapplicationmanagementsystem.controller;

import com.kss.learn.jobapplicationmanagementsystem.entity.Application;
import com.kss.learn.jobapplicationmanagementsystem.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/saveApplication/{applicantId}")
    public ResponseEntity<Application> saveApplication(@PathVariable Long applicantId, @RequestBody Application application) {
        return ResponseEntity.ok(applicationService.saveApplication(applicantId, application));
    }

}