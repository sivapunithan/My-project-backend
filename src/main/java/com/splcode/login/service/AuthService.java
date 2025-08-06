package com.splcode.login.service;

import com.splcode.login.dto.LoginRequest;
import com.splcode.login.dto.LoginResponse;
import com.splcode.login.dto.SignupRequest;
import com.splcode.login.model.User;
import com.splcode.login.repository.UserRepository;
import com.splcode.login.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Signup logic
    public String signup(SignupRequest signupRequest) {
        // 1. Check if username already exists
        if (userRepo.findByUsername(signupRequest.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");

        }

        // 2. Create user object and encode password
        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setRole("USER"); // default role

        // 3. Save to DB
        userRepo.save(user);

        return "User registered successfully";
    }


    public LoginResponse login(LoginRequest request) {
        User user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new LoginResponse(token);
    }
}
