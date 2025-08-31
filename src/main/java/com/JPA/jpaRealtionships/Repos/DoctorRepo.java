package com.JPA.jpaRealtionships.Repos;

import com.JPA.jpaRealtionships.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {
}