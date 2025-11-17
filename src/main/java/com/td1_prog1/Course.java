package com.td1_prog1;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Course {
    private int id;
    private String title;
    private int credit;
    private Teacher teacher;
}
