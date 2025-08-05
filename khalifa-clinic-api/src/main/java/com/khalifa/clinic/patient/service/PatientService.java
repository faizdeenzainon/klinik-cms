package com.khalifa.clinic.patient.service;

import com.khalifa.clinic.patient.model.Patient;
import java.util.List;


public interface PatientService {

    List<Patient> getAllPatients();
    Patient getPatientById(Long id);
    Patient savePatient(Patient patient);
    Patient updatePatient(Long id, Patient patient);
    void deletePatient(Long id);

}
