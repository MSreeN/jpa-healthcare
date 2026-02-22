package com.learn.healthcare;

import com.learn.healthcare.model.MedicalRecord;
import com.learn.healthcare.model.Patient;
import com.learn.healthcare.repo.MedicalRecordRepo;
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
	@Autowired
	private MedicalRecordRepo medicalRecordRepo;

	@PersistenceContext
	EntityManager entityManager;

	public static void main(String[] args) {
		SpringApplication.run(HealthcareApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {

		//fetching
//		Patient patient = patientRepo.findById(302L).orElseThrow();
//		Patient mergedPatient = entityManager.merge(patient);
//		patient.setName("Sample");
//		mergedPatient.setName("test2");


		//mappings

		Patient p1 = new Patient();
		p1.setName("New patient");
		p1.setAge("40");
		MedicalRecord m1 = new MedicalRecord();
		m1.setDiagnosis("fever");
		p1.setMedicalRecord(m1);
		MedicalRecord medRes = medicalRecordRepo.save(m1);
		Patient res = patientRepo.save(p1);
		System.out.println(medRes.getPatient());
    }
}
