package com.code.AMS.repositories;

import com.code.AMS.Entity.Applicant;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantPagingAndSortingRepository
        extends PagingAndSortingRepository<Applicant, Long> {
}
