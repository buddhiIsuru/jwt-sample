package com.example.jwtsecurity.service;

import com.example.jwtsecurity.dto.UserDTO;
import com.example.jwtsecurity.entity.User;
import com.example.jwtsecurity.exception.UserNameAlreadyExistsException;
import com.example.jwtsecurity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String username, String password,String userRole) {

        if (userRepository.findByUsername(username).isPresent()) {
            throw new UserNameAlreadyExistsException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(userRole);

        return userRepository.save(user);
    }

    public User updateUser(Long id, UserDTO userDTO) {

        User existUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existUser.setId(id);
        existUser.setUsername(userDTO.getUsername());
        return userRepository.save(existUser);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw  new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }
}
