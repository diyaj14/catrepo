package com.employee.giraffe.Service;

import com.employee.giraffe.model.UserModel;
import com.employee.giraffe.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//find info from userrepo

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    public final UserModel findUser(String username) throws UsernameNotFoundException{
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
    }
}
