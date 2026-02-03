package com.code.AMS.Service;

import com.code.AMS.Entity.Applicant;
import com.code.AMS.Entity.Job;
import com.code.AMS.repositories.ApplicantJpaRepository;
import com.code.AMS.repositories.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicantJpaRepository applicantRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public Applicant addJobToApplicant(Long applicantId, Long jobId) {
        Optional<Applicant> applicant = applicantRepository.findById(applicantId);
        Optional<Job> job = jobRepository.findById(jobId);

        if (applicant.isPresent() && job.isPresent()) {
            applicant.get().getJobs().add(job.get());
            applicantRepository.save(applicant.get());
            return applicant.get();
        } else {
            throw new IllegalArgumentException("Applicant or Job not found");
        }
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        Optional<Job> job = jobRepository.findById(id);
        return job.orElse(null);
    }
}
