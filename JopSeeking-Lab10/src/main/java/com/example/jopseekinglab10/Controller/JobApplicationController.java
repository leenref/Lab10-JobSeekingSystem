package com.example.jopseekinglab10.Controller;

import com.example.jopseekinglab10.ApiResponse.ApiResponse;
import com.example.jopseekinglab10.Model.JobApplication;
import com.example.jopseekinglab10.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-application")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobApplications() {
        return ResponseEntity.status(200).body(jobApplicationService.getJobApplications());
    }

    // Apply For Job
    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(@RequestBody @Valid JobApplication jobApplication, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        boolean applied = jobApplicationService.applyForJob(jobApplication);

        if (!applied) {
            return ResponseEntity.status(404).body(new ApiResponse("User or JobPost does not exist"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Job application submitted successfully"));
    }

    // Withdraw Job Application
    @DeleteMapping("/withdraw/{id}")
    public ResponseEntity<?> withdrawJobApplication(@PathVariable Integer id) {
        boolean withdrawn = jobApplicationService.withdrawApplication(id);

        if (!withdrawn) {
            return ResponseEntity.status(400).body(new ApiResponse("Job application not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Job application withdrawn successfully"));
    }
}

