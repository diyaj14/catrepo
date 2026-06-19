package com.employee.giraffe.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Department {
    @Id
    private int id;
    private String department;
}
