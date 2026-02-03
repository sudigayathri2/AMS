package com.code.AMS.Service;
import com.code.AMS.Entity.Applicant;
import com.code.AMS.Entity.Application;
import com.code.AMS.Entity.Resume;
import com.code.AMS.repositories.ApplicantCrudRepository;
import com.code.AMS.repositories.ApplicantJpaRepository;
import com.code.AMS.repositories.ApplicantPagingAndSortingRepository;

import com.code.AMS.repositories.ApplicantPagingAndSortingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicantService {
    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;
    @Autowired
    private ApplicantPagingAndSortingRepository applicantPagingAndSortingRepository;
    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;
    public List<Applicant> getAllApplicants() {
        return applicantCrudRepository.findAll();
    }
    public List<Applicant> getApplicantByStatus(String status) {
        return applicantJpaRepository.findByStatusOrderByNameAsc(status);
    }
    public List<Applicant> getApplicantByPartialName(String name) {
        return applicantJpaRepository.findApplicantsByPartialName(name);
    }
    public Applicant saveApplicantCrud(Applicant applicant) {
        Resume resume=applicant.getResume();
        List<Application> applications=applicant.getApplications();
        if(resume!=null) {
            resume.setApplicant(applicant);
        }

        if(applications!=null){
            for( Application application : applications){
                application.setApplicant(applicant);
            }
        }
        return applicantJpaRepository.save(applicant);
    }

    public Iterable<Applicant> getApplicantsWithPagination(int page, int size) {
        return applicantPagingAndSortingRepository.findAll(PageRequest.of(page,size));
    }

}