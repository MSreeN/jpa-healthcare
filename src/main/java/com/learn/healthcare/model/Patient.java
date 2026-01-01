package com.learn.healthcare.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Patient {
    @Id
    private Long id;
    private String name;
    private String age;
}
