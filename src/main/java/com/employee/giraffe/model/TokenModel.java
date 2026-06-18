package com.employee.giraffe.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="tokenmodel")
public class TokenModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String token;
    LocalDateTime createdAt;
    LocalDateTime expiresAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserModel user;
}
