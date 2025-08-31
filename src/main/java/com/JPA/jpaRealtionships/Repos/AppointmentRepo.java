package com.JPA.jpaRealtionships.Repos;

import com.JPA.jpaRealtionships.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface AppointmentRepo extends JpaRepository<Appointment, Long> {
}