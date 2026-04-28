package com.example.demo.services;

import org.springframework.stereotype.Service;
import com.example.demo.dto.UserRequestDTO;
import com.example.demo.errors.DuplicatedEmailException;
import com.example.demo.errors.InvalidEmailException;
import com.example.demo.errors.InvalidPasswordException;
import com.example.demo.errors.UnauthorizedException;
import com.example.demo.errors.UserNotFoundException;
import com.example.demo.model.entitys.UserFactory;
import com.example.demo.model.entitys.User;
import com.example.demo.model.repositorys.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserFactory userFactory;

    public UserService(UserRepository userRepository, UserFactory  userFactory) {
        this.userRepository = userRepository;
        this.userFactory = userFactory;
    }

    public User create(UserRequestDTO request){
        if(!userFactory.isValidPassword(request.getPassword())){
            throw new InvalidPasswordException("Password must be at least 8 characters long.");
        }
        if(!userFactory.isValidEmail(request.getEmail())){
            throw new InvalidEmailException("Invalid email address.");
        }
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new DuplicatedEmailException("Email already in use.");
        }    
        User user = userFactory.createUser(request.getEmail(), request.getPassword());
        return userRepository.save(user);
    }

    public void login(UserRequestDTO request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("Invalid email or password."));
        if (!userFactory.matches(request.getPassword(), user.getPassword())){
            throw new UnauthorizedException("Invalid email or password.");
        }
        return;
    }
}
