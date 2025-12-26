package com.kss.learn.jobapplicationmanagementsystem.repository;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicantJpaRepo extends JpaRepository<Applicant, Long> {

    List<Applicant> findAllByStatus(String status); // Query Method

    List<Applicant> findApplicantsByStatusOrderByNameAsc(String status); // Query Method

    @Query("SELECT a FROM Applicant a WHERE a.name LIKE %:name%")
    List<Applicant> findApplicantsByPartialName(@Param("name") String name); // Custom Query Method

}