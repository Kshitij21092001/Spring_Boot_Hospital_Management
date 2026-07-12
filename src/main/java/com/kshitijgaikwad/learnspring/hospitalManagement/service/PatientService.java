package com.kshitijgaikwad.learnspring.hospitalManagement.service;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Patient;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public Patient findPatientById(Long id) {
        Patient p1=patientRepository.findById(id).orElseThrow();
        Patient p2=patientRepository.findById(id).orElseThrow();

        System.out.println(p1==p2);

        p1.setName("Yoyo");

        patientRepository.save(p1);//no need to do this as we are in transactional context
        //so while committing, dirty checks are done to check if anything is updated, and
        //if yes, then that is stored automatically
        return p1;
    }
}
