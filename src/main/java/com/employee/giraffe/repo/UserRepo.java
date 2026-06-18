package com.employee.giraffe.repo;
import com.employee.giraffe.model.UserModel;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepo extends JpaRepository<UserModel,Integer>{
    Optional<UserModel> findByUsername(String username);
    Optional<UserModel> findByEmail(String email);
}
