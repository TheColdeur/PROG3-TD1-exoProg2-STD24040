package com.td1_prog1;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class Member {
    private int id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String email;
    private String phoneNumber;
    public Member(int id, String firstName, String lastName, LocalDate dateOfBirth, String email, String phoneNumber){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
}
