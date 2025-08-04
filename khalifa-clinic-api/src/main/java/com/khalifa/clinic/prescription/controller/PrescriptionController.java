package com.khalifa.clinic.prescription.controller;

import com.khalifa.clinic.prescription.model.Prescription;
import com.khalifa.clinic.prescription.repository.PrescriptionRepository;
import com.khalifa.clinic.prescription.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prescription")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final PrescriptionRepository prescriptionRepository;

    @Autowired
    public PrescriptionController(PrescriptionService prescriptionService, PrescriptionRepository prescriptionRepository) {
        this.prescriptionService = prescriptionService;
        this.prescriptionRepository = prescriptionRepository;
    }

    @GetMapping
    public List<Prescription> getAllPatients() {
        return prescriptionRepository.findAll();
    }

    @PostMapping
    public Prescription createPatient(@RequestBody Prescription patient) {
        return prescriptionRepository.save(patient);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prescription> updatePatient(@PathVariable Long id, @RequestBody Prescription patient) {
        Prescription updated = prescriptionService.updatePrescription(id, patient);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPatientById(@PathVariable Long id) {
        Prescription patient = prescriptionService.getPrescriptionById(id);
        if (patient != null) {
            return ResponseEntity.ok(patient);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        prescriptionService.deletePrescription(id);
    }

}
