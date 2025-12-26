package com.kss.learn.jobapplicationmanagementsystem.repository;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
//public interface ApplicantCrudRepo extends CrudRepository<Applicant, Integer> {
//}
public interface ApplicantCrudRepo extends ListCrudRepository<Applicant, Integer> {
}
