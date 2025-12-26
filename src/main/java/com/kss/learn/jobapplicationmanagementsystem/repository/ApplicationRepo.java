package com.kss.learn.jobapplicationmanagementsystem.repository;

import com.kss.learn.jobapplicationmanagementsystem.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepo extends JpaRepository<Application, Integer> {

}