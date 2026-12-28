package com.example.forceapp.controller;

import com.example.forceapp.model.TestEntity;
import com.example.forceapp.service.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestController {
    private final TestService testService;

    @PostMapping
    public TestEntity create(@RequestBody TestEntity entity) {
        return testService.saveTestEntity(entity.getName(), entity.getDescription());
    }

    @GetMapping
    public List<TestEntity> getAll() {
        return testService.getAllEntities();
    }
}