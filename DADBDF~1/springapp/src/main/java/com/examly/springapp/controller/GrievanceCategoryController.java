package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {
    
    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;
    
    @PostMapping
    public ResponseEntity<GrievanceCategory> addGrievanceCategory(@RequestBody GrievanceCategory grievanceCategory) {
        GrievanceCategory saved = grievanceCategoryRepository.save(grievanceCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllGrievanceCategories() {
        List<GrievanceCategory> categories = grievanceCategoryRepository.findAll();
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getGrievanceCategoryById(@PathVariable Long id) {
        Optional<GrievanceCategory> category = grievanceCategoryRepository.findById(id);
        return category.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategory(@PathVariable Long id, @RequestBody GrievanceCategory grievanceCategory) {
        grievanceCategory.setId(id);
        GrievanceCategory updated = grievanceCategoryRepository.save(grievanceCategory);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategories(@PathVariable String query) {
        List<GrievanceCategory> categories = grievanceCategoryRepository.findByCategoryNameContaining(query);
        return ResponseEntity.ok(categories);
    }
}