package com.td1_prog1;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Grade {
    private Student student;
    private Exam exam;
    private double initalValue;
    private List<History> history = new ArrayList<>();

    public double getGradeAt(Instant t){
        return history.stream()
                        .filter(v -> v.getDateHour().isBefore(t))
                        .max((h1, h2) -> h1.getDateHour().compareTo(h2.getDateHour()))
                        .map(v -> v.getValue())
                        .orElse(initalValue);
    }
}
