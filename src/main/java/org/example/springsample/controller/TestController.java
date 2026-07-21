package org.example.springsample.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/test")
public class TestController {

    @GetMapping
    //@PreAuthorize("permitAll()")
    public ResponseEntity<?> test() {
        return ResponseEntity.ok().body("UNAUTHENTIFICATED");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<?> testAdmin() {
        return ResponseEntity.ok().body("ADMIN");
    }

    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_ADMIN')")
    @GetMapping("/user")
    public ResponseEntity<?> testUser() {
        return ResponseEntity.ok().body("USER");
    }

}
