package com.JPA.jpaRealtionships;

import com.JPA.jpaRealtionships.Entity.Appointment;
import com.JPA.jpaRealtionships.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public  void  testCreateAppointment(){
        Appointment appointment =  Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
                .reason("Cancer")
                .build();
        appointmentService.creteNewAppointment(appointment , 1L , 2L);
    }

}
