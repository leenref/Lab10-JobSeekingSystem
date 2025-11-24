package com.example.jopseekinglab10.Repository;

import com.example.jopseekinglab10.JopSeekingLab10Application;
import com.example.jopseekinglab10.Model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Integer> {
}
