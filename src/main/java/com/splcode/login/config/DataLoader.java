package com.splcode.login.config;

import com.splcode.login.model.User;
import com.splcode.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        if (repo.findByUsername("siva").isEmpty()) {
            User user = new User();
            user.setUsername("siva");
            user.setPassword(encoder.encode("2003")); // plain password → bcrypt
            user.setRole("USER");

            repo.save(user);
            System.out.println("✅ Test user 'siva' inserted with password '2003'");
        }
    }
}
