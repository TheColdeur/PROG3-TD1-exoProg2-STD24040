package com.td1_prog1;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class Tutor extends Member{
    private String relation;
    public Tutor(int id, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber, String relation){
        super(id, firstName, lastName, dateOfBirth, email, phoneNumber);
        this.relation = relation;
    }
}
