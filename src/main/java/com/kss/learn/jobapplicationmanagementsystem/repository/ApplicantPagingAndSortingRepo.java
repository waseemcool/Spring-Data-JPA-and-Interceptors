package com.kss.learn.jobapplicationmanagementsystem.repository;

import com.kss.learn.jobapplicationmanagementsystem.entity.Applicant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
//public interface ApplicantPagingAndSortingRepo extends PagingAndSortingRepository<Applicant, Long> {
//}
//public interface ApplicantPagingAndSortingRepo extends ListPagingAndSortingRepository<Applicant, Long> {
//}
public interface ApplicantPagingAndSortingRepo extends ListPagingAndSortingRepository<Applicant, Long>, CrudRepository<Applicant, Long> {
}