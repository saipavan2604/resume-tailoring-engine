package com.resume.tailoring.profile.controller;

import com.resume.tailoring.common.dto.StudentProfileDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @PostMapping
    public ResponseEntity<StudentProfileDTO> createProfile(@RequestBody StudentProfileDTO profile) {
        profile.setId("mock-student-id");
        return ResponseEntity.ok(profile);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentProfileDTO> getProfile(@PathVariable String id) {
        StudentProfileDTO dto = new StudentProfileDTO();
        dto.setId(id);
        dto.setName("Sample Student");
        dto.setEmail("student@example.com");
        dto.setSkills(List.of("Java", "Spring Boot", "SQL"));
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<StudentProfileDTO>> list() {
        return ResponseEntity.ok(Collections.emptyList());
    }
}
