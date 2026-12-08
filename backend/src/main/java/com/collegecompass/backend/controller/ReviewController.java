package com.collegecompass.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.collegecompass.backend.dto.ReviewRequest;
import com.collegecompass.backend.dto.ReviewResponse;
import com.collegecompass.backend.service.ReviewService;

import jakarta.validation.Valid;

@RestController
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/api/colleges/{collegeId}/reviews")
    public ReviewResponse addReview(@PathVariable Long collegeId,
                                    @Valid @RequestBody ReviewRequest request) {
        return reviewService.addReview(collegeId, request);
    }

    @GetMapping("/api/colleges/{collegeId}/reviews")
    public List<ReviewResponse> getReviews(@PathVariable Long collegeId) {
        return reviewService.getApprovedReviews(collegeId);
    }

    @PutMapping("/api/reviews/{id}/approve")
    public ReviewResponse approve(@PathVariable Long id) {
        return reviewService.approve(id);
    }
}