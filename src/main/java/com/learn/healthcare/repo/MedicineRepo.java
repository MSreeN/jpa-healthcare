package com.learn.healthcare.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.healthcare.model.Medicine;

@Repository
public interface MedicineRepo extends JpaRepository<Medicine, Long>{
  
}
