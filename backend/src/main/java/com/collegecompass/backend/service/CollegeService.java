package com.collegecompass.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.collegecompass.backend.entity.College;
import com.collegecompass.backend.exception.ResourceNotFoundException;
import com.collegecompass.backend.repository.CollegeRepository;

@Service
public class CollegeService {

    private final CollegeRepository collegeRepository;

    public CollegeService(CollegeRepository collegeRepository) {
        this.collegeRepository = collegeRepository;
    }

    public College addCollege(College college) {
        return collegeRepository.save(college);
    }

    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    public College getCollegeById(Long id) {
        return collegeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("College not found with id: " + id));
    }

    public College updateCollege(Long id, College updated) {
        College existing = getCollegeById(id);
        existing.setName(updated.getName());
        existing.setCity(updated.getCity());
        existing.setState(updated.getState());
        existing.setType(updated.getType());
        existing.setEstablishedYear(updated.getEstablishedYear());
        existing.setApprovals(updated.getApprovals());
        existing.setAddress(updated.getAddress());
        existing.setMapLink(updated.getMapLink());
        existing.setDescription(updated.getDescription());
        existing.setWebsite(updated.getWebsite());
        existing.setInstagramUrl(updated.getInstagramUrl());
        existing.setFacebookUrl(updated.getFacebookUrl());
        existing.setLinkedinUrl(updated.getLinkedinUrl());
        existing.setYoutubeUrl(updated.getYoutubeUrl());
        existing.setHostelInfo(updated.getHostelInfo());
        existing.setLibraryInfo(updated.getLibraryInfo());
        existing.setSource(updated.getSource());
        existing.setLastUpdated(updated.getLastUpdated());
        return collegeRepository.save(existing);
    }

    public void deleteCollege(Long id) {
        College existing = getCollegeById(id);
        collegeRepository.delete(existing);
    }
}