package com.employee.giraffe.Service;

import com.employee.giraffe.model.TokenModel;
import com.employee.giraffe.repo.TokenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TokenService {

    @Autowired
    private TokenRepo tokenRepo;


    //get expiry time from application.propereties
    @Value("${app.security.token-ttl-ms}")
    private long tokenTtlMs;


    //uuid token logic
    public ResponseEntity<?> generatetoken() {
        String token = UUID.randomUUID().toString();
        TokenModel entity = new TokenModel();
        entity.setToken(token);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setExpiresAt(LocalDateTime.now().plusMinutes(tokenTtlMs / 60000));
        tokenRepo.save(entity);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    //validate against expiration
    public boolean isTokenValid(String token) {
         TokenModel Token=tokenRepo.findByToken(token).orElse(null);

        if (Token==null)
                return false;
        if (Token.getExpiresAt().isAfter(LocalDateTime.now()))
              return true;
        return false;
    }


}