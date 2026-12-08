package com.collegecompass.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.collegecompass.backend.entity.CollegeCourse;
import com.collegecompass.backend.service.CollegeCourseService;

@RestController
@RequestMapping("/api/colleges/{collegeId}/courses")
public class CollegeCourseController {

    private final CollegeCourseService service;

    public CollegeCourseController(CollegeCourseService service) {
        this.service = service;
    }

    @PostMapping
    public CollegeCourse addCourse(@PathVariable Long collegeId,
                                   @RequestBody Map<String, Number> body) {
        Long courseId = body.get("courseId").longValue();
        Double fees = body.get("yearlyFees").doubleValue();
        return service.addCourseToCollege(collegeId, courseId, fees);
    }

    @GetMapping
    public List<CollegeCourse> getCourses(@PathVariable Long collegeId) {
        return service.getCoursesOfCollege(collegeId);
    }
}