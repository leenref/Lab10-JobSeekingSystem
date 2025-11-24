package com.example.jopseekinglab10.Service;

import com.example.jopseekinglab10.Model.JobApplication;
import com.example.jopseekinglab10.Model.JobPost;
import com.example.jopseekinglab10.Model.User;
import com.example.jopseekinglab10.Repository.JobApplicationRepository;
import com.example.jopseekinglab10.Repository.JobPostRepository;
import com.example.jopseekinglab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public List<JobApplication> getJobApplications() {
        return jobApplicationRepository.findAll();
    }

    public boolean applyForJob(JobApplication jobApplication) {
        User user = userRepository.findById(jobApplication.getUserId()).orElse(null);
        if (user == null) return false;

        JobPost jobPost = jobPostRepository.findById(jobApplication.getJobPostId()).orElse(null);
        if (jobPost == null) return false;

        jobApplicationRepository.save(jobApplication);
        return true;
    }

    public boolean withdrawApplication(Integer id) {
        JobApplication application = jobApplicationRepository.findById(id).orElse(null);
        if (application == null) return false;

        jobApplicationRepository.delete(application);
        return true;
    }
}

