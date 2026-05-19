package com.JWT.Security.demo.Security;

import com.JWT.Security.demo.Model.User;
import com.JWT.Security.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("yash").isEmpty()) {
            User user = new User();
            user.setUsername("yash");
            user.setPassword(passwordEncoder.encode("123"));
            user.setRole("ADMIN");
            userRepository.save(user);
            System.out.println("✅ Test user inserted!");
        }
    }
}
