package com.learn.healthcare.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.healthcare.model.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {
  
}
