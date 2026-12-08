package com.collegecompass.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.collegecompass.backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
