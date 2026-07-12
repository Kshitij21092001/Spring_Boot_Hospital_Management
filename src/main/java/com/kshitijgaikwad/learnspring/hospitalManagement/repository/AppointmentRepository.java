package com.kshitijgaikwad.learnspring.hospitalManagement.repository;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}