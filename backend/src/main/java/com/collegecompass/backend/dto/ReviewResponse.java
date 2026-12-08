package com.collegecompass.backend.dto;

import lombok.Data;

@Data
public class ReviewResponse {
    private Long id;
    private String reviewerName;
    private String branch;
    private Integer yearOfStudy;
    private String pros;
    private String cons;
    private Integer facultyRating;
    private Integer placementRating;
    private Integer hostelRating;
    private Integer campusRating;
    private Integer valueRating;
    private boolean verified;
    private boolean approved;
}