package com.kshitijgaikwad.learnspring.hospitalManagement.repository;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}