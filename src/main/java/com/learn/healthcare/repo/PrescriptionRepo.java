package com.learn.healthcare.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.healthcare.model.Prescription;

public interface PrescriptionRepo extends JpaRepository<Prescription, Long>{
  
}
