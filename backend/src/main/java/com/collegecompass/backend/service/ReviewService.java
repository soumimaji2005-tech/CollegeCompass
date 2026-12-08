package com.collegecompass.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.collegecompass.backend.dto.ReviewRequest;
import com.collegecompass.backend.dto.ReviewResponse;
import com.collegecompass.backend.entity.College;
import com.collegecompass.backend.entity.Review;
import com.collegecompass.backend.entity.User;
import com.collegecompass.backend.exception.DuplicateResourceException;
import com.collegecompass.backend.exception.ResourceNotFoundException;
import com.collegecompass.backend.repository.CollegeRepository;
import com.collegecompass.backend.repository.ReviewRepository;
import com.collegecompass.backend.repository.UserRepository;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final CollegeRepository collegeRepository;
    private final UserRepository userRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         CollegeRepository collegeRepository,
                         UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.collegeRepository = collegeRepository;
        this.userRepository = userRepository;
    }

    public ReviewResponse addReview(Long collegeId, ReviewRequest req) {
        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new ResourceNotFoundException("College not found with id: " + collegeId));
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + req.getUserId()));

        if (reviewRepository.existsByUserIdAndCollegeId(user.getId(), collegeId)) {
            throw new DuplicateResourceException("You have already reviewed this college");
        }

        Review r = new Review();
        r.setUser(user);
        r.setCollege(college);
        r.setPros(req.getPros());
        r.setCons(req.getCons());
        r.setFacultyRating(req.getFacultyRating());
        r.setPlacementRating(req.getPlacementRating());
        r.setHostelRating(req.getHostelRating());
        r.setCampusRating(req.getCampusRating());
        r.setValueRating(req.getValueRating());
        r.setAnonymous(req.isAnonymous());
        r.setBranch(req.getBranch());
        r.setYearOfStudy(req.getYearOfStudy());
        r.setVerified(user.isVerified());
        r.setApproved(false);
        return toResponse(reviewRepository.save(r));
    }

    public List<ReviewResponse> getApprovedReviews(Long collegeId) {
        collegeRepository.findById(collegeId)
                .orElseThrow(() -> new ResourceNotFoundException("College not found with id: " + collegeId));
        return reviewRepository.findByCollegeIdAndApprovedTrue(collegeId)
                .stream().map(this::toResponse).toList();
    }

    public ReviewResponse approve(Long reviewId) {
        Review r = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + reviewId));
        r.setApproved(true);
        return toResponse(reviewRepository.save(r));
    }

    private ReviewResponse toResponse(Review r) {
        ReviewResponse res = new ReviewResponse();
        res.setId(r.getId());
        res.setReviewerName(r.isAnonymous() ? "Anonymous" : r.getUser().getName());
        res.setBranch(r.getBranch());
        res.setYearOfStudy(r.getYearOfStudy());
        res.setPros(r.getPros());
        res.setCons(r.getCons());
        res.setFacultyRating(r.getFacultyRating());
        res.setPlacementRating(r.getPlacementRating());
        res.setHostelRating(r.getHostelRating());
        res.setCampusRating(r.getCampusRating());
        res.setValueRating(r.getValueRating());
        res.setVerified(r.isVerified());
        res.setApproved(r.isApproved());
        return res;
    }
}