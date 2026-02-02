package com.learn.healthcare;

import com.learn.healthcare.model.Patient;
import com.learn.healthcare.repo.PatientRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HealthcareApplication implements CommandLineRunner {

	@Autowired
	private PatientRepo patientRepo;

	@PersistenceContext
	EntityManager entityManager;

	public static void main(String[] args) {
		SpringApplication.run(HealthcareApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {

		//fetching
		Patient patient = patientRepo.findById(302L).orElseThrow();
		Patient mergedPatient = entityManager.merge(patient);
		patient.setName("Sample");
		mergedPatient.setName("test2");



    }
}
