package com.JPA.jpaRealtionships.service;

import com.JPA.jpaRealtionships.Entity.Insurance;
import com.JPA.jpaRealtionships.Entity.Patient;
import com.JPA.jpaRealtionships.Repos.InsuranceRepo;
import com.JPA.jpaRealtionships.Repos.PatientRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class InsuranceService {

    private final InsuranceRepo  insuranceRepo;
    private final PatientRepo patientRepo;

    public InsuranceService(InsuranceRepo insuranceRepo, PatientRepo patientRepo) {
        this.insuranceRepo = insuranceRepo;
        this.patientRepo = patientRepo;
    }

    @Transactional
    public void  assignInsuranceToPatient(Insurance insurance , Long  patintId){
        Patient patient = patientRepo.findById(patintId)
                .orElseThrow(()->
                    new EntityNotFoundException("Patient Not Found Bhai ")
                );
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        patientRepo.save(patient);
    }

    @Transactional
    public Patient disaccociateInsuranceFromPatient(Long patientId) {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id: " + patientId));

        patient.setInsurance(null);
        return patient;
    }


}
