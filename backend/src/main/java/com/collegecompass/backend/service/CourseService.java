package com.collegecompass.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.collegecompass.backend.entity.Course;
import com.collegecompass.backend.exception.ResourceNotFoundException;
import com.collegecompass.backend.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Course updateCourse(Long id, Course updated) {
        Course existing = getCourseById(id);
        existing.setName(updated.getName());
        existing.setDuration(updated.getDuration());
        existing.setEligibility(updated.getEligibility());
        return courseRepository.save(existing);
    }

    public void deleteCourse(Long id) {
        Course existing = getCourseById(id);
        courseRepository.delete(existing);
    }
}