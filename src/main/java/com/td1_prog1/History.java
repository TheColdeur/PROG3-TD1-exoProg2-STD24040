package com.td1_prog1;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class History {
    private double value;
    private Instant dateHour;
}
