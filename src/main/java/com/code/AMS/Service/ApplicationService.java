package com.code.AMS.Service;

import com.code.AMS.Entity.Applicant;

import com.code.AMS.Entity.Application;
import com.code.AMS.Entity.Resume;
import com.code.AMS.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {
    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private ApplicantJpaRepository applicantJpaRepository;

    public Application saveApplication(Long ApplicantId,Application application) {
        Optional<Applicant> applicantOptional = applicantJpaRepository.findById(ApplicantId);
        if (applicantOptional.isPresent()) {
            Applicant applicant = applicantOptional.get();
            application.setApplicant(applicant);
            return applicationRepository.save(application);
        } else {
            throw new RuntimeException("applicant not found with id" + ApplicantId);
        }
    }

}