package com.collegecompass.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.collegecompass.backend.entity.College;
import com.collegecompass.backend.entity.CollegeCourse;
import com.collegecompass.backend.entity.Course;
import com.collegecompass.backend.exception.ResourceNotFoundException;
import com.collegecompass.backend.repository.CollegeCourseRepository;
import com.collegecompass.backend.repository.CollegeRepository;
import com.collegecompass.backend.repository.CourseRepository;

@Service
public class CollegeCourseService {

    private final CollegeCourseRepository collegeCourseRepository;
    private final CollegeRepository collegeRepository;
    private final CourseRepository courseRepository;

    public CollegeCourseService(CollegeCourseRepository collegeCourseRepository,
                                CollegeRepository collegeRepository,
                                CourseRepository courseRepository) {
        this.collegeCourseRepository = collegeCourseRepository;
        this.collegeRepository = collegeRepository;
        this.courseRepository = courseRepository;
    }

    public CollegeCourse addCourseToCollege(Long collegeId, Long courseId, Double yearlyFees) {
        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new ResourceNotFoundException("College not found with id: " + collegeId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        CollegeCourse cc = new CollegeCourse();
        cc.setCollege(college);
        cc.setCourse(course);
        cc.setYearlyFees(yearlyFees);
        return collegeCourseRepository.save(cc);
    }

    public List<CollegeCourse> getCoursesOfCollege(Long collegeId) {
        collegeRepository.findById(collegeId)
                .orElseThrow(() -> new ResourceNotFoundException("College not found with id: " + collegeId));
        return collegeCourseRepository.findByCollegeId(collegeId);
    }
}