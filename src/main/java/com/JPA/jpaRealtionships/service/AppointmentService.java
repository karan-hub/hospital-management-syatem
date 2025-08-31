package com.JPA.jpaRealtionships.service;

import com.JPA.jpaRealtionships.Entity.Appointment;
import com.JPA.jpaRealtionships.Entity.Doctor;
import com.JPA.jpaRealtionships.Entity.Patient;
import com.JPA.jpaRealtionships.Repos.AppointmentRepo;
import com.JPA.jpaRealtionships.Repos.DoctorRepo;
import com.JPA.jpaRealtionships.Repos.PatientRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepo appointmentRepo;
    private  final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;

    public void  creteNewAppointment(Appointment appointment ,  Long doctorId ,  Long patientId){
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow();
        Patient patient =  patientRepo.findById(patientId).orElseThrow();

//        if (appointment.getId() != null) throw  new IllegalAccessException(" ")
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment);
        appointmentRepo.save(appointment);
    }

    public void  reAssignAppointment(Long appointmentId ,  Long doctorId ){
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow();
        Appointment  appointment =  appointmentRepo.findById(appointmentId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().save(appointment);
    }


}
