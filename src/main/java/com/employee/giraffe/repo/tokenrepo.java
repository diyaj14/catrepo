package com.employee.giraffe.repo;

import com.employee.giraffe.model.tokenmodel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface tokenrepo extends JpaRepository<tokenmodel,Integer> {
    Optional<tokenmodel> findByToken(String token);
}
