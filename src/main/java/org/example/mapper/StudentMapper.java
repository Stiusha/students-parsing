package org.example.mapper;

import org.example.dto.Student;
import org.example.dto.StudentResult;

public class StudentMapper {

    public StudentResult toStudentResult(Student student) {
        String studentName = student.getName();
        StudentResult studentResult = new StudentResult();
        studentResult.setName(studentName);

        double maxGrade = student.getMath() + student.getPhysics() + student.getUkrainian() + student.getSchoolGPA();
        studentResult.setScore(maxGrade);

        return studentResult;
    }
}
