package com.employee.giraffe.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmployeeResponse {

    private int id;
    private String name;
    private String domain;
    private int experience;
    private int salary;
    private LocalDateTime dob;
    private LocalDateTime joined;
}
