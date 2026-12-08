package com.collegecompass.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegecompass.backend.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    boolean existsByUserIdAndCollegeId(Long userId, Long collegeId);
    List<Review> findByCollegeIdAndApprovedTrue(Long collegeId);
}