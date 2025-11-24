package com.example.jopseekinglab10.Controller;

import com.example.jopseekinglab10.ApiResponse.ApiResponse;
import com.example.jopseekinglab10.Model.JobPost;
import com.example.jopseekinglab10.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-post")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobPosts() {
        return ResponseEntity.status(200).body(jobPostService.getJobPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJobPost(@RequestBody @Valid JobPost jobPost, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        jobPostService.addJobPost(jobPost);
        return ResponseEntity.status(200).body(new ApiResponse("Job post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJobPost(@PathVariable Integer id, @RequestBody @Valid JobPost jobPost, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        boolean updated = jobPostService.updateJobPost(id, jobPost);
        if (!updated) {
            return ResponseEntity.status(404).body(new ApiResponse("Job post not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Job post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer id) {
        boolean deleted = jobPostService.deleteJobPost(id);

        if (!deleted) {
            return ResponseEntity.status(404).body(new ApiResponse("Job post not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Job post deleted successfully"));
    }
}

