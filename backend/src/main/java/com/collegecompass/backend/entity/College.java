package com.collegecompass.backend.entity;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "college")
@Data
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @NotBlank(message = "College name is required")
    @Column(nullable = false)
    private String name;

    private String city;
    private String state;
    private String type;
    private Integer establishedYear;
    private String approvals;
    private String address;
    private String mapLink;

    @Column(length = 2000)
    private String description;

    private String website;
    private String instagramUrl;
    private String facebookUrl;
    private String linkedinUrl;
    private String youtubeUrl;
    private String hostelInfo;
    private String libraryInfo;
    private String source;
    private LocalDate lastUpdated;
}