package com.kshitijgaikwad.learnspring.hospitalManagement.service;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Appointment;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Doctor;
import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Patient;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.AppointmentRepository;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.DoctorRepository;
import com.kshitijgaikwad.learnspring.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment,Long doctorId, Long patientId){
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        Patient patient=patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId()!=null)throw new IllegalArgumentException("Appointment already exists");
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        //this is to maintain bidirectional mapping
        patient.getAppointments().add(appointment);

        appointmentRepository.save(appointment);
        return appointment;
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId){
        Appointment appointment =  appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);//this will automatically call update coz it is dirty now

        doctor.getAppointments().add(appointment);//maintain bidirectional consistency
        return appointment;
    }
}
