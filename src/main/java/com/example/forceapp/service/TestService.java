package com.example.forceapp.service;

import com.example.forceapp.model.TestEntity;
import com.example.forceapp.repository.TestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TestService {
    private final TestRepository testRepository;

    public TestEntity saveTestEntity(String name, String description) {
        TestEntity entity = TestEntity.builder()
                .name(name)
                .description(description)
                .build();
        return testRepository.save(entity);
    }

    public List<TestEntity> getAllEntities() {
        return testRepository.findAll();
    }
}