package com.JPA.jpaRealtionships.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(nullable = false , length = 40)
    private  String  name;

    @Column(nullable = false , length = 1)
    private Character gender;

    @Column(nullable = false , length = 40)
    private  String mail;


    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup ;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;

//    @OneToOne(cascade = {CascadeType.MERGE , CascadeType.DETACH })
    @OneToOne(cascade = {CascadeType.ALL } , orphanRemoval = true)
    @JoinColumn(name = "patient_insurance_id")
    private  Insurance insurance;

    @OneToMany(mappedBy = "patient" , fetch = FetchType.LAZY)
    private List<Appointment> appointments = new ArrayList<>();
}
