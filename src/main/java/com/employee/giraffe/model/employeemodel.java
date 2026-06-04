package com.employee.giraffe.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="employeemodel")
public class employeemodel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String domain;
    private int salary;

}
