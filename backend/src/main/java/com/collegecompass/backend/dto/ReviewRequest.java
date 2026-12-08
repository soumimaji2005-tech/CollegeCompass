package com.collegecompass.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ReviewRequest {
    @NotNull(message = "userId is required")
    private Long userId;

    @Size(max = 1000) private String pros;
    @Size(max = 1000) private String cons;

    @NotNull @Min(1) @Max(5) private Integer facultyRating;
    @NotNull @Min(1) @Max(5) private Integer placementRating;
    @NotNull @Min(1) @Max(5) private Integer hostelRating;
    @NotNull @Min(1) @Max(5) private Integer campusRating;
    @NotNull @Min(1) @Max(5) private Integer valueRating;

    private boolean anonymous;
    private String branch;
    private Integer yearOfStudy;
}
