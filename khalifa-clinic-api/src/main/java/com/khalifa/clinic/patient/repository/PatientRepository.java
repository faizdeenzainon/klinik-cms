package com.khalifa.clinic.patient.repository;

import com.khalifa.clinic.patient.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}