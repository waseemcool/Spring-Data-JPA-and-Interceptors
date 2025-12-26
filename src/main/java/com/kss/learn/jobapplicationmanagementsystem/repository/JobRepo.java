package com.kss.learn.jobapplicationmanagementsystem.repository;

import com.kss.learn.jobapplicationmanagementsystem.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepo extends JpaRepository<Job, Long> {
}
