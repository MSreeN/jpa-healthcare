package com.learn.healthcare.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity
public class Medicine {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;

  @ManyToMany(mappedBy = "medicines")
  private List<Prescription> prescriptions;

  @Override
  public String toString() {
    return "Medicine [id=" + id + ", name=" + name + ", prescriptions=" + prescriptions + "]";
  }
}
