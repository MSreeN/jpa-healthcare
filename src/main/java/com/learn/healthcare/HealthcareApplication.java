package com.learn.healthcare;

import com.learn.healthcare.model.Doctor;
import com.learn.healthcare.model.MedicalRecord;
import com.learn.healthcare.model.Medicine;
import com.learn.healthcare.model.Patient;
import com.learn.healthcare.model.Prescription;
import com.learn.healthcare.repo.DoctorRepo;
import com.learn.healthcare.repo.MedicalRecordRepo;
import com.learn.healthcare.repo.MedicineRepo;
import com.learn.healthcare.repo.PatientRepo;
import com.learn.healthcare.repo.PrescriptionRepo;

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

	@Autowired
	MedicineRepo medicineRepo;

	@Autowired
	PrescriptionRepo prescriptionRepo;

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
		
		Doctor doctor2 = new Doctor();
		doctor.setName("doctor2");
		// Exception occurs with this code as we are trying to save doctor again with p2 using save method again which is a new transaction different from first save method from patientRepo so doctor object gets detached by the time it is added to p2.
		//Note: doctor is in transient state (diff from detached state) before first save method.
		Patient p1 = new Patient();
		p1.setName("p11");
		p1.setAge("20");
		p1.setDoctor(doctor);
		// patientRepo.save(p1);
		
		Patient p2 = new Patient();
		p2.setName("p22");
		p2.setAge("22");
		p2.setDoctor(doctor);
		// patientRepo.save(p2);
		// List<Patient> patientList = patientRepo.saveAll(List.of(p1, p2));
		doctor.setPatients(List.of(p1, p2));
		// entityManager.persist(p2);
		// entityManager.persist(p1);
		// doctorRepo.save(doctor);

		log.info("-------------------------");
		log.info("Patients of {} doctor is {}", doctor.getName());

		// cascade delete
		// doctorRepo.deleteById(doctorRepo.findById(19L).get().getId());

		log.info("-------------------------------------------------");
		//cascade merge
		Doctor managedDoctor = doctorRepo.findById(1L).orElseThrow();

		managedDoctor.setName("updated doctor 1");

		List<Patient> managedPatients = patientRepo.findByDoctorId(managedDoctor.getId());

		managedPatients.get(0).setName("Updated patient");
		managedDoctor.setPatients(managedPatients);
		// doctorRepo.save(managedDoctor);

		//ManyToMany

		Medicine m1 = new Medicine();
		m1.setName("m1");
		Medicine m2 = new Medicine();
		m2.setName("m4");
		Medicine m3 = new Medicine();
		m3.setName("m5");
		// medicineRepo.saveAll(List.of(m1, m2, m3));

		Prescription pr1 = new Prescription();
		Prescription pr2 = new Prescription();
		Prescription pr3 = new Prescription();
		pr1.setMedicines(List.of(m1, m2));
		pr2.setMedicines(List.of(m2, m3));
		pr3.setMedicines(List.of(m1, m3));
		// prescriptionRepo.saveAll(List.of(pr1, pr2, pr3));
		Medicine fetchedMedicine = medicineRepo.findById(3L).get();
		// log.info("Prescription of medicine {} is {}", fetchedMedicine.getId(), fetchedMedicine.getPrescriptions());

		fetchedMedicine.getPrescriptions().forEach(ele-> System.out.println(ele.getId()));


		
	}
}
