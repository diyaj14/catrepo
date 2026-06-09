package com.employee.giraffe.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="employeemodel")
public class employeemodel {
    @Id
    private Integer id;
    private String name;
    private String domain;
    private int experience;
    private LocalDateTime dob;
    private LocalDateTime joined;
    private int salary;


}
