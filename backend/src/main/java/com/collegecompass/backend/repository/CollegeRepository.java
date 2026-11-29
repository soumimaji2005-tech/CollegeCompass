package com.collegecompass.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegecompass.backend.entity.College;

public interface CollegeRepository extends JpaRepository<College, Long> {
}