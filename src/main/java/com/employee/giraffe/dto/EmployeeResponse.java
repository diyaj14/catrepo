package com.employee.giraffe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
    private int id;
    private String name;
    private String domain;
    private long experience;
    private long salary;
    private LocalDateTime dob;
    private LocalDateTime joined;
    private int department_id;
    private String department_name;

}
