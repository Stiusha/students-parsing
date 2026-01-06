package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private String name;
    private Integer age;
    private String gender;
    private Integer ukrainian;
    private Integer math;
    private Integer physics;
    private Double schoolGPA;
}
