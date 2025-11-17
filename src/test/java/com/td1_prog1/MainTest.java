package com.td1_prog1;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Student jean;
    private Student henry;

    private Teacher albert;
    private Teacher newton;
    
    private Tutor tutor;

    private Course prog2;
    private Course sys2;

    private Exam prog2Exam1;
    private Exam prog2Exam2;
    private Exam sys2Exam;

    private Grade grade1prog2;
    private Grade grade2prog2;
    private Grade gradesys2;

    private Main main;

    @BeforeEach
    void setUp() {

        tutor = new Tutor(
                100, "Henry", "Rakotodrazafy", LocalDate.of(1980, 1, 1), 
                "tutor@test.com", 
                "034 61 220 20",
                "parent"
        );

        jean = new Student(
                1, "Jean", "Jack",
                LocalDate.of(2005, 5, 10),
                "jean@test.com",
                "033 40 404 44",
                "K3",
                tutor
        );

        henry = new Student(
                2, "Henry", "Point Carre",
                LocalDate.of(2004, 8, 22),
                "henry@test.com",
                "032 32 322 22",
                "K3",
                tutor
        );

        albert = new Teacher(
                10, "Albert", "Einstein",
                LocalDate.of(1970, 3, 14),
                "einstein@gmail.com",
                "032 29 979 24",
                "sys2"
        );

        newton = new Teacher(20, "Isaac", "Newton",
                LocalDate.of(1980, 01, 04), 
                "newton@gmail.com", 
                "032 26 572 19", 
                "prog2"
        );

        prog2 = new Course(1, "prog2", 5, newton);
        sys2 = new Course(2, "sys2", 3, albert);

        prog2Exam1 = new Exam(
                1, "prog2 First Exam", prog2,
                Instant.parse("2025-01-10T10:00:00Z"),
                2
        );

        prog2Exam2 = new Exam(
                2, "prog2 Final Exam", prog2,
                Instant.parse("2025-04-29T10:00:00Z"),
                3
        );

        sys2Exam = new Exam(
                3, "sys2 Exam", sys2,
                Instant.parse("2025-01-20T10:00:00Z"),
                1
        );

        grade1prog2 = new Grade(
                jean,
                prog2Exam1,
                12.0,
                List.of(new History(14.0, Instant.parse("2025-01-15T10:00:00Z")), 
                new History(15.5, Instant.parse("2025-02-15T11:00:00Z")))
        );

        grade2prog2 = new Grade(
                jean,
                prog2Exam2,
                10.0,
                List.of(new History(11.0, Instant.parse("2025-04-15T10:00:00Z")))
        );

        gradesys2 = new Grade(
                jean,
                sys2Exam,
                13.0,
                List.of()
        );

        main = new Main(List.of(grade1prog2, grade2prog2, gradesys2));
    }

    @Test
    void getExamGradeWithInitialValue() {
        double result = main.getExamGrade(prog2Exam1, jean, Instant.parse("2025-01-11T10:00:00Z"));
        assertEquals(12.0, result);
    }

    @Test
    void getExamGradeAtLatestUpgrade() {
        double result = main.getExamGrade(prog2Exam1, jean, Instant.parse("2025-01-20T10:00:00Z"));
        assertEquals(14.0, result);
    }

    @Test
    void getExamGradeWithNoGrade() {
        Double result = main.getExamGrade(prog2Exam1, henry, Instant.now());
        assertEquals(0.0, result);
    }

    @Test
    void getCourseGradeAtLatestUpgrade() {
        Instant t = Instant.parse("2025-10-01T00:00:00Z");

        double result = main.getCourseGrade(prog2, jean, t);
        assertEquals(12.8, result);
    }
    
    @Test
    void getCourseGradeWithInitialValue(){
        Instant t = Instant.parse("2025-01-10T00:00:00Z");

        double result = main.getCourseGrade(prog2, jean, t);
        assertEquals(10.8, result);
    }

    @Test
    void testGetCourseGradeWithNoExamForCourse() {
        double result = main.getCourseGrade(sys2, henry, Instant.now());
        assertEquals(0.0, result);
    }
}
