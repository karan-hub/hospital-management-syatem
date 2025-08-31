package com.JPA.jpaRealtionships;

import com.JPA.jpaRealtionships.Entity.Insurance;
import com.JPA.jpaRealtionships.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public  void  testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 12))
                .build();
        insuranceService.assignInsuranceToPatient(insurance,1L);
    }


}
