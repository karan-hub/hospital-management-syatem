package com.JPA.jpaRealtionships.Repos;

import com.JPA.jpaRealtionships.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
}