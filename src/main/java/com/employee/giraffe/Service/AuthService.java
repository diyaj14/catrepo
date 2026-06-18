package com.employee.giraffe.Service;
import com.employee.giraffe.dto.AuthRequest;
import com.employee.giraffe.model.UserModel;
import com.employee.giraffe.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;
@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final RestTemplate restTemplate;

    public ResponseEntity<String> register(AuthRequest request) {
        if (userRepo.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        UserModel user = new UserModel();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepo.save(user);
        return tokenService.generatetoken();
    }
    public ResponseEntity<String> authenticateWithGoogle(String idToken) {
        String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + idToken;
        Map<String, Object> googleResponse = restTemplate.getForObject(url, Map.class);

        if (googleResponse == null || googleResponse.get("email") == null) {
            return ResponseEntity.badRequest().body("Invalid Google token");
        }

        String email = (String) googleResponse.get("email");
        String name = (String) googleResponse.get("name");

        UserModel user = userRepo.findByEmail(email).orElseGet(() -> {
            UserModel newUser = new UserModel();
            newUser.setEmail(email);
            newUser.setUsername(name != null ? name : email);
            newUser.setPassword("");
            return userRepo.save(newUser);
        });

        String token = tokenService.generateTokenForUser(user);
        return ResponseEntity.ok(token);
    }

}

