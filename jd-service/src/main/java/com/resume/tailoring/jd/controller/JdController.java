package com.resume.tailoring.jd.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/jds")
public class JdController {

    @PostMapping("/parse")
    public ResponseEntity<Map<String, Object>> parseJd(@RequestBody Map<String, String> request) {
        String jdText = request.getOrDefault("text", "");
        // placeholder simple extraction
        Map<String, Object> parsed = Map.of(
                "title", "Backend Engineer",
                "requiredSkills", new String[]{"Java", "Spring Boot", "SQL"},
                "rawText", jdText
        );
        return ResponseEntity.ok(parsed);
    }
}
