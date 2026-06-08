package com.employee.giraffe.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="employeemodel")
public class employeemodel {
    @Id
    private int id;
    private String name;
    private String domain;
    private int salary;
//    @OneToOne
//    @JoinColumn(name = "employee_id", referencedColumnName = "id")
//    private employeemodel employee;


}
