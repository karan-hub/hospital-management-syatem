package com.JPA.jpaRealtionships.Entity;

public class LombokTest {
    public static void main(String[] args) {
        Patient p = new Patient();
        p.setName("Karan");   // <- does this compile?
        System.out.println(p.getName());

    }
}
