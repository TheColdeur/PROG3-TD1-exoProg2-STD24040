package com.td1_prog1;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class Student extends Member {
    private String group;
    private Tutor tutor;
    public Student(int id, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber, String group, Tutor tutor){
        super(id, firstName, lastName, dateOfBirth, email, phoneNumber);
        this.group = group;
        this.tutor = tutor;
    }
}
