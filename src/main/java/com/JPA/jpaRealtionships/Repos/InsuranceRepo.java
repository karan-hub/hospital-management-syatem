package com.JPA.jpaRealtionships.Repos;

import com.JPA.jpaRealtionships.Entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface InsuranceRepo extends JpaRepository<Insurance, Long> {
}