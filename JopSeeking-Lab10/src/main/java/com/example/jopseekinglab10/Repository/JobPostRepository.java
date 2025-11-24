package com.example.jopseekinglab10.Repository;

import com.example.jopseekinglab10.Model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobPostRepository extends JpaRepository<JobPost,Integer> {
}
