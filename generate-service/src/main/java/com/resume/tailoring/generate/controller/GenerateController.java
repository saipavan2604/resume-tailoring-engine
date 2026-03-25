package com.resume.tailoring.generate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/generation")
public class GenerateController {

    @PostMapping("/resume")
    public ResponseEntity<Map<String, Object>> generateResume(@RequestBody Map<String, Object> payload) {
        // Minimal stub - for real use, integrate template engine + docx generation.
        Map<String, Object> response = Map.of(
          "status", "success",
          "filePath", "/data/resumes/student_101/jd_101/resume_backend.docx"
        );
        return ResponseEntity.ok(response);
    }
}
