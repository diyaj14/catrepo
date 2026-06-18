package com.employee.giraffe.controller;

import com.employee.giraffe.Service.AuthService;
import com.employee.giraffe.Service.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class TokenController {

    private final TokenService tokenservice;
    private final AuthService authService;

    @PostMapping("/auth/token")
    public ResponseEntity<String> generateToken() {
        return tokenservice.generatetoken();
    }
    @PostMapping("/auth/google")
    public ResponseEntity<String> googleSignIn(@RequestBody Map<String, String> request) {
        String idToken = request.get("idToken");
        if (idToken == null) {
            return ResponseEntity.badRequest().body("idToken is required");
        }
        return authService.authenticateWithGoogle(idToken);
    }
    @GetMapping("/home")
    public ResponseEntity<String> home(HttpServletRequest request) {
        String token = (String) request.getSession().getAttribute("AUTH_TOKEN");
        return ResponseEntity.ok("Logged in! Your token: " + token);
    }
}