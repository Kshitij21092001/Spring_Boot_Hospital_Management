package com.kshitijgaikwad.learnspring.hospitalManagement;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Appointment;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Insurance;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Patient;
import com.kshitijgaikwad.learnspring.hospitalManagement.service.AppointmentService;
import com.kshitijgaikwad.learnspring.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

        Patient patient=insuranceService.assignInsuranceToPatient(insurance,1L);
        System.out.println(patient);

        Patient newPatient=insuranceService.disaccociateInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026,7,13,14,0))
                .reason("Cancer")
                .build();

        Appointment newAppointment=appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(newAppointment);

        var updatedAppointment=appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(),3L);

        System.out.println(updatedAppointment);
    }
}
