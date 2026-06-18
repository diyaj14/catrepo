package com.employee.giraffe.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="users")
@Data
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique=true,nullable=false)
    private String username;
    @Column(nullable=false)
    private String password;
    @Column(unique=true)
    private String email;

}
