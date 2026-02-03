package com.code.AMS.Service;

import com.code.AMS.Entity.Applicant;
import com.code.AMS.Entity.Resume;
import com.code.AMS.repositories.ApplicantJpaRepository;
import com.code.AMS.repositories.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class ResumeService {

    @Autowired
    ApplicantJpaRepository applicantJpaRepository;

    @Autowired
    ResumeRepository resumeRepository;

    public Resume addResume(Long applicantId, Resume resume) {
        Optional<Applicant> applicantOptional=applicantJpaRepository.findById(applicantId);
        if(applicantOptional.isPresent()){
            Applicant applicant=applicantOptional.get();
            resume.setApplicant(applicant);
            return  resumeRepository.save(resume);
        }
        else {
            throw  new RuntimeException("Applicant not found with id"+ applicantId);
        }
    }
}
