package com.td1_prog1;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class Teacher extends Member {
    private String speciality;
    public Teacher(int id, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber, String speciality){
        super(id, firstName, lastName, dateOfBirth, email, phoneNumber);
        this.speciality = speciality;
    }
}
