package com.khalifa.clinic.prescription.service.impl;

import com.khalifa.clinic.prescription.model.Prescription;
import com.khalifa.clinic.prescription.repository.PrescriptionRepository;
import com.khalifa.clinic.prescription.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionRepository patientRepository;

    @Override
    public List<Prescription> getAllPrescription() {
        return patientRepository.findAll();
    }

    @Override
    public Prescription getPrescriptionById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    @Override
    public Prescription savePrescription(Prescription patient) {
        return patientRepository.save(patient);
    }

    @Override
    public Prescription updatePrescription(Long id, Prescription patientDetails) {
        Prescription existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

//        existingPatient.setFullName(patientDetails.getFullName());
//        existingPatient.setPhoneNumber(patientDetails.getPhoneNumber());

        return patientRepository.save(existingPatient);
    }

    @Override
    public void deletePrescription(Long id) {
        Prescription patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));
        patientRepository.delete(patient);
    }
}
