package com.kshitijgaikwad.learnspring.hospitalManagement.repository;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}