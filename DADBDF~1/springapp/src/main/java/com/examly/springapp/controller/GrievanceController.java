package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @PostMapping
    public ResponseEntity<?> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(grievanceRepository.save(grievance));
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> grievances = grievanceRepository.findAll();
        if (grievances.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(grievances);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {
        Optional<Grievance> grievance = grievanceRepository.findById(id);
        if (grievance.isEmpty()) {
            return ResponseEntity.status(404).body("Grievance not found");
        }
        return ResponseEntity.ok(grievance.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id, @RequestBody Grievance grievance) {
        return ResponseEntity.ok(grievanceRepository.save(grievance));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable Long id) {
        grievanceRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}