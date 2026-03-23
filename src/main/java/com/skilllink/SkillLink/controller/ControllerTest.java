package com.skilllink.SkillLink.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ControllerTest {

    @GetMapping
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Hello!");
    }

    @GetMapping("/freelance")
    @PreAuthorize("hasRole('ROLE_ROLE_FREELANCE')")
    public ResponseEntity<String> helloFreelance() {
        return ResponseEntity.ok("Hello From Freelance!");
    }
    @GetMapping("/client")
    @PreAuthorize("hasRole('ROLE_ROLE_CLIENT')")
    public ResponseEntity<String> hellocLIENT() {
        return ResponseEntity.ok("Hello From Client!");
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ROLE_ROLE_ADMIN')")
    public ResponseEntity<String> helloAdmin() {
        return ResponseEntity.ok("Hello From Admin!");
    }
}