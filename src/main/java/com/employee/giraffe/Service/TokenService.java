package com.employee.giraffe.Service;

import com.employee.giraffe.model.TokenModel;
import com.employee.giraffe.model.UserModel;
import com.employee.giraffe.repo.TokenRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TokenService {


    private final TokenRepo tokenRepo;
    //get expiry time from application.propereties
    @Value("${app.security.token-ttl-ms}")
    private long tokenTtlMs;
    public String generateTokenForUser(UserModel user) {
        String token = UUID.randomUUID().toString();
        TokenModel entity = new TokenModel();
        entity.setToken(token);
        entity.setUser(user);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(tokenTtlMs / 60000));
        tokenRepo.save(entity);
        return token;
    }
    //uuid token logic
    public ResponseEntity<String> generatetoken() {
        String token = UUID.randomUUID().toString();
        TokenModel entity = new TokenModel();
        entity.setToken(token);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(tokenTtlMs / 60000));
        tokenRepo.save(entity);
        return ResponseEntity.ok(token);
    }
    //validate against expiration
    public boolean isTokenValid(String reqToken) {
         TokenModel token=tokenRepo.findByToken(reqToken).orElse(null);
        if (token==null)
                return false;
        if (token.getExpiresAt().isAfter(LocalDateTime.now()))
              return true;
        return false;
    }
}