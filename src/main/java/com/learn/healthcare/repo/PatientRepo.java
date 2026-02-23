package com.learn.healthcare.repo;

import com.learn.healthcare.model.Patient;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepo extends JpaRepository<Patient, Long> {

  List<Patient> findByDoctorId(Long id);
}
