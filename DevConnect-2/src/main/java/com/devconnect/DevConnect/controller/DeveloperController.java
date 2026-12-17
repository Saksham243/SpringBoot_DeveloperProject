package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/api/v1/developers")
@RestController
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping
    public ResponseEntity<List<DeveloperResponse>> getDevelopers() {
        return ResponseEntity.ok(developerService.getAllDevelopers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponse> getDeveloperById(@PathVariable Long id) {
        Optional<DeveloperResponse> developer = developerService.getDeveloperById(id);

        if(developer.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(developer.get());
    }

    @GetMapping("/search")
    public ResponseEntity<List<DeveloperResponse>> getDeveloperBySkill(@RequestParam String skill) {
        return ResponseEntity.ok(developerService.getDevelopersBySkill(skill));
    }

    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper(
            @Valid @RequestBody CreateDeveloperRequestDTO request) {

        DeveloperResponse response = developerService.createDeveloper(request);

        if(response == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponse> replaceDeveloper(
            @PathVariable Long id, @Valid @RequestBody CreateDeveloperRequestDTO request) {

        if(developerService.getDeveloperById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        DeveloperResponse response = developerService.replaceDeveloper(id, request);

        if(response == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DeveloperResponse> updateDeveloper(
            @PathVariable Long id, @Valid @RequestBody PatchDeveloperRequestDTO request) {

        if(developerService.getDeveloperById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        DeveloperResponse response = developerService.updateDeveloper(id, request);

        if(response == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.ok(response);
    }
}