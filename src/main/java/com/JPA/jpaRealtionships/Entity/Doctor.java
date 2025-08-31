package com.JPA.jpaRealtionships.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.apachecommons.CommonsLog;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(nullable = false)
    private  String name ;

    @Column(nullable = false)
    private  String specialization;

    @Column(nullable = false)
    private String email;

    @CreationTimestamp
    private LocalDate createdAt;

    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;

    @OneToOne(mappedBy = "headOfDepartment")
    private  Department department;

    @ManyToMany
    @JoinTable(
            name = "doctor_departments",
            joinColumns =  @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "department_id")
    )
    private  Set<Department> departments = new HashSet<>();
}
