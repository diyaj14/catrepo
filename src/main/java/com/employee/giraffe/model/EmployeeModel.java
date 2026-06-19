package com.employee.giraffe.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="employeemodel")
public class EmployeeModel {
    @Id
    private Integer id;
    private String name;
    private String domain;
    private long experience;
    private LocalDateTime dob;
    private LocalDateTime joined;
    private long salary;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
}
