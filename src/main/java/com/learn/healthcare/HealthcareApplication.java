package com.learn.healthcare;

import com.learn.healthcare.model.Patient;
import com.learn.healthcare.repo.PatientRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HealthcareApplication implements CommandLineRunner {

	@Autowired
	private PatientRepo patientRepo;

	public static void main(String[] args) {
		SpringApplication.run(HealthcareApplication.class, args);
	}

	@Override
	@Transactional
	public void run(String... args) throws Exception {
        try {
            Patient patient = new Patient("Nag", "24");
            patientRepo.save(patient);
            throw new RuntimeException("some random exception");
        } catch (RuntimeException e) {
//            throw new RuntimeException(e);
        }
    }
}
