package com.learn.healthcare.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity
public class Prescription {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToMany
  @JoinTable(
    name = "prescription_medicine",
    joinColumns = @JoinColumn(name = "prescription_id"),
    inverseJoinColumns = @JoinColumn(name = "medicines_id"))
  private List<Medicine> medicines;

  @Override
  public String toString() {
    return "Prescription [id=" + id + ", medicines=" + medicines + "]";
  }
}
