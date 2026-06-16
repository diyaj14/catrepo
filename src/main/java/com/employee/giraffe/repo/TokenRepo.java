package com.employee.giraffe.repo;

import com.employee.giraffe.model.TokenModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepo extends JpaRepository<TokenModel, Integer> {
    Optional<TokenModel> findByToken(String token);
}
