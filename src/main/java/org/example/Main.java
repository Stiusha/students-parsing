package org.example;

import org.example.dto.StudentResult;
import org.example.dto.Student;
import org.example.mapper.StudentMapper;
import org.example.utils.FileManager;
import org.example.utils.JsonManager;
import org.example.utils.ListManager;
import tools.jackson.core.type.TypeReference;

import java.util.*;

import static org.example.utils.Constants.RESULT_PATH;
import static org.example.utils.Constants.STUDENTS_PATH;

public class Main {

    private static final StudentMapper studentMapper = new StudentMapper();
    private static final JsonManager jsonManager = new JsonManager();
    private static final FileManager fileManager = new FileManager();
    private static final ListManager listManager = new ListManager();

    public static void main(String[] args) {
        String studentsJson = fileManager.readFile(STUDENTS_PATH);

        List<Student> studentList = jsonManager.readList(studentsJson, new TypeReference<>() {});

        //1
        List<StudentResult> studentResultList = studentList.stream()
                .map(studentMapper::toStudentResult)
                .sorted((o1, o2) -> o2.getScore().compareTo(o1.getScore()))
                .toList();

        List<StudentResult> approvedList = studentResultList.subList(0, 25);
        List<StudentResult> rejectedList = studentResultList.subList(25, studentResultList.size());
        for (int i = 0; i < approvedList.size(); i++) {
            approvedList.get(i).setStatus(i < 3 ? "Budget" : "Contract");
        }
        String resultListJson = jsonManager.toJson(approvedList);
        fileManager.writeFile(RESULT_PATH, resultListJson);

        //2
        approvedList.forEach(System.out::println);
        rejectedList = rejectedList.stream().peek(it -> it.setStatus("Reject")).toList();
        System.out.println();
        rejectedList.forEach(System.out::println);

        //3
        List<List<StudentResult>> groups = listManager.splitListByGroups(approvedList, 4);
        listManager.printGroups(groups);
    }
}