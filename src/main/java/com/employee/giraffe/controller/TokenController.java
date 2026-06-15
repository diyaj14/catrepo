package com.employee.giraffe.controller;

import com.employee.giraffe.Service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {

    @Autowired
    private TokenService tokenservice;

    @PostMapping("/auth/token")
    public ResponseEntity<?> generateToken() {
        return tokenservice.generatetoken();
    }
}