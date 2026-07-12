package com.kshitijgaikwad.learnspring.hospitalManagement.repository;

import com.kshitijgaikwad.learnspring.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}