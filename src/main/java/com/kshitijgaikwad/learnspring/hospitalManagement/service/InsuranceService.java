package com.kshitijgaikwad.learnspring.hospitalManagement.service;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Appointment;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Insurance;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Patient;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.InsuranceRepository;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient=patientRepository.findById(patientId)
                .orElseThrow(()->new EntityNotFoundException("Patient not found: "+patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);//this is just to maintain bidirectional consistency

        return patient;
    }

    @Transactional
    public Patient disaccociateInsuranceFromPatient(Long patientId){
        Patient patient=patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(null);
        return patient;
    }
}
