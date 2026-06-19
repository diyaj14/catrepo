package com.employee.giraffe.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Data
public class Department {
    @Id
    private int id;
    private String department;
}
