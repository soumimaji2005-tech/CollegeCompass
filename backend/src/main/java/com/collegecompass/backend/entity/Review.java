package com.collegecompass.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Entity
@Table(name = "review", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "college_id"}))
@Data
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "college_id")
    private College college;

    @Column(length = 1000)
    private String pros;

    @Column(length = 1000)
    private String cons;

    private Integer facultyRating;
    private Integer placementRating;
    private Integer hostelRating;
    private Integer campusRating;
    private Integer valueRating;

    private boolean anonymous;
    private String branch;
    private Integer yearOfStudy;
    private boolean verified;
    private boolean approved;
}