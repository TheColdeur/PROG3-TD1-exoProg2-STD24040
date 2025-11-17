package com.td1_prog1;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Main {
    private List<Grade> grades;

    public double getExamGrade(Exam exam, Student student, Instant t){
        return grades.stream()
                .filter(g -> g.getExam().equals(exam) && g.getStudent().equals(student))
                .findFirst()
                .map(g -> g.getGradeAt(t))
                .orElse(0.0);
    }

    public double getCourseGrade(Course course, Student student, Instant t){
        double finalGrades = 0;
        List<Grade> courseGrades = grades.stream()
                                        .filter(g -> g.getStudent().equals(student) && g.getExam().getCourse().equals(course))
                                        .collect(Collectors.toList());
        if (courseGrades.size() == 0) {
            return 0;
        }

        double totalGrade = 0;
        double totalCoefficient = 0;

        for (int i = 0; i < courseGrades.size(); i++){
            double grade = courseGrades.get(i).getGradeAt(t);
            double coefficient = courseGrades.get(i).getExam().getCoefficient();

            totalGrade += grade * coefficient;
            totalCoefficient += coefficient; 
        }
        
        finalGrades = totalGrade / totalCoefficient;
        return finalGrades;
    }
}