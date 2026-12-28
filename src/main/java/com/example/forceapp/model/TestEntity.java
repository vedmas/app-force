package com.example.forceapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "test_entities")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
}