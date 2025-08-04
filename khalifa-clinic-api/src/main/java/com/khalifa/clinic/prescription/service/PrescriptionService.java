package com.khalifa.clinic.prescription.service;

import com.khalifa.clinic.prescription.model.Prescription;

import java.util.List;


public interface PrescriptionService {

    List<Prescription> getAllPrescription();
    Prescription getPrescriptionById(Long id);
    Prescription savePrescription(Prescription patient);
    Prescription updatePrescription(Long id, Prescription patient);
    void deletePrescription(Long id);

}
