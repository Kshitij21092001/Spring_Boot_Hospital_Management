package com.kshitijgaikwad.learnspring.hospitalManagement;

import com.kshitijgaikwad.learnspring.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Patient;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.type.BloodGroupType;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.PatientRepository;
import com.kshitijgaikwad.learnspring.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList=patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods(){
//        Patient patient=patientService.findPatientById(1L);
//        System.out.println(patient);
//         Patient patient=patientRepository.findByName("Diya Patel").orElseThrow();
//         System.out.println(patient);

        //List<Patient> patientList=patientRepository.findByBornAfterDate(LocalDate.of(1993,3,14));

        Page<Patient> patientList=patientRepository.findAllPatients(PageRequest.of(1, 2, Sort.by("name","birth_date")));
        for(Patient p:patientList){
            System.out.println(p);
        }
//
//        List<Object[]> bloodGroupList=patientRepository.countEachBloodGroupType();
//        for(Object[] bloodGroup:bloodGroupList){
//            System.out.println(bloodGroup[0]+" "+bloodGroup[1]);
//        }

//        int rowsUpdated=patientRepository.updateNameWithId("Arav Sharma",1L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupCountResponseEntity> bloodGroupList=patientRepository.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponse:bloodGroupList){
//            System.out.println(bloodGroupCountResponse);
//        }
    }
}
