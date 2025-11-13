package com.example.note.presentation.web;

import com.example.note.application.service.VersionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor

public class HealthController {
    private final VersionService versionService;
    @GetMapping("/health")
    public Map<String,Object> health(){
        return Map.of("status","UP","version",versionService.info());
    }
}
