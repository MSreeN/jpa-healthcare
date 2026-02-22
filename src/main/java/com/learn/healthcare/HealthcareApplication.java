package com.learn.healthcare;

import com.learn.healthcare.model.Doctor;
import com.learn.healthcare.model.MedicalRecord;
import com.learn.healthcare.model.Patient;
import com.learn.healthcare.repo.DoctorRepo;
import com.learn.healthcare.repo.MedicalRecordRepo;
import com.learn.healthcare.repo.PatientRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class HealthcareApplication implements CommandLineRunner {
	@Autowired
	private PatientRepo patientRepo;
	@Autowired
	private MedicalRecordRepo medicalRecordRepo;
	@Autowired
	private DoctorRepo doctorRepo;

	@PersistenceContext
	EntityManager entityManager;

	public static void main(String[] args) {
		SpringApplication.run(HealthcareApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {

		// fetching
		// Patient patient = patientRepo.findById(302L).orElseThrow();
		// Patient mergedPatient = entityManager.merge(patient);
		// patient.setName("Sample");
		// mergedPatient.setName("test2");

		// mappings
		// one to one mapping
		// Patient p1 = new Patient();
		// p1.setName("New patient");
		// p1.setAge("40");
		// MedicalRecord m1 = new MedicalRecord();
		// m1.setDiagnosis("fever");
		// p1.setMedicalRecord(m1);
		// MedicalRecord medRes = medicalRecordRepo.save(m1);
		// Patient res = patientRepo.save(p1);
		// System.out.println(medRes.getPatient());

		// many to one mapping

		Doctor doctor = new Doctor();
		doctor.setName("doctor1");

		Patient p1 = new Patient();
		p1.setName("p1");
		p1.setAge("20");
		p1.setDoctor(doctor);

		Patient p2 = new Patient();
		p2.setName("p2");
		p2.setAge("22");
		p2.setDoctor(doctor);
		List<Patient> patientList = patientRepo.saveAll(List.of(p1, p2));
		doctorRepo.save(doctor);

		log.info("-------------------------");
		log.info("Patients of {} doctor is {}", doctor.getName(), patientList);
	}
}
