package com.resume.tailoring.match.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @PostMapping
    public ResponseEntity<Map<String, Object>> calculateMatch(@RequestBody Map<String, Object> payload) {
        Map<String, Object> profile = (Map<String, Object>) payload.get("profile");
        Map<String, Object> jd = (Map<String, Object>) payload.get("jd");

        int score = 0;
        if (profile != null && jd != null) {
            List<String> profileSkills = (List<String>) profile.getOrDefault("skills", List.of());
            List<String> jdSkills = (List<String>) jd.getOrDefault("requiredSkills", List.of());
            int matched = 0;
            for (String s : jdSkills) {
                if (profileSkills.contains(s)) {
                    matched++;
                }
            }
            score = (int) ((matched / (double) Math.max(1, jdSkills.size())) * 100);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("score", score);
        result.put("missingSkills", List.of("Kafka", "AWS"));
        result.put("strengths", List.of("Java", "Spring Boot", "SQL"));

        return ResponseEntity.ok(result);
    }
}