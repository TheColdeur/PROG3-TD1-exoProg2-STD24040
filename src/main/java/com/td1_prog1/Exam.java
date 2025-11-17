package com.td1_prog1;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Exam {
    private int id;
    private String title;
    private Course course;
    private Instant dateHour;
    private int coefficient;
}
