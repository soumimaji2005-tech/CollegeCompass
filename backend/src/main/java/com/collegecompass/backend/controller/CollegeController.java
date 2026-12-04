package com.collegecompass.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.collegecompass.backend.entity.College;
import com.collegecompass.backend.service.CollegeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }

    @PostMapping
public College addCollege(@Valid @RequestBody College college) {
    return collegeService.addCollege(college);
}

@PutMapping("/{id}")
public College updateCollege(@PathVariable Long id, @Valid @RequestBody College college) {
    return collegeService.updateCollege(id, college);
}

    @GetMapping
    public List<College> getAllColleges() {
        return collegeService.getAllColleges();
    }

    @GetMapping("/{id}")
    public College getCollegeById(@PathVariable Long id) {
        return collegeService.getCollegeById(id);
    }
   
@DeleteMapping("/{id}")
public void deleteCollege(@PathVariable Long id) {
    collegeService.deleteCollege(id);
}
}