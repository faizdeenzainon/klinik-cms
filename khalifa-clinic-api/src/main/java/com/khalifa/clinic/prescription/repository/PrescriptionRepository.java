package com.khalifa.clinic.prescription.repository;

import com.khalifa.clinic.prescription.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
}