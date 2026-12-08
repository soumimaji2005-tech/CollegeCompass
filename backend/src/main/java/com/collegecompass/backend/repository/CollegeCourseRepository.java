package com.collegecompass.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegecompass.backend.entity.CollegeCourse;

public interface CollegeCourseRepository extends JpaRepository<CollegeCourse, Long> {
    List<CollegeCourse> findByCollegeId(Long collegeId);
}