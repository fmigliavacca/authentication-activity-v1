package com.example.demo.model.entitys;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.NoArgsConstructor;

@Component
@NoArgsConstructor
public class UserFactory {
    public boolean isValidPassword(String password) {
        return password != null && password.length() >= 8; 
    }   

    public boolean isValidEmail(String email) {
        return email != null && email.contains("@"); 
    }

    public String encrypt(String password) {
        PasswordEncoder passwordEncoder = new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
        password = passwordEncoder.encode(password);
        return password; 
    }

    public User createUser(String email, String password) {
        return new User(email, this.encrypt(password));
    }

    public boolean matches(String rawPassword, String encodedPassword) {
        PasswordEncoder passwordEncoder = new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
