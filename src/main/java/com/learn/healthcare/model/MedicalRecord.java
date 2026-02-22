package com.learn.healthcare.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class MedicalRecord {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private long id;

  private String diagnosis;

  @OneToOne(mappedBy = "medicalRecord")
  Patient patient;
  
}
