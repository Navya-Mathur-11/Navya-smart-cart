package com.smartcart.userservice.service;

import com.smartcart.userservice.dto.UserDTO;
import com.smartcart.userservice.entity.User;
import com.smartcart.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.smartcart.userservice.security.JwtUtil;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
private final JwtUtil jwtUtil;
    @Override
    public String registerUser(UserDTO userDTO) {

        User user = new User();

        user.setUsername(userDTO.getUsername());

        user.setPassword(
                passwordEncoder.encode(userDTO.getPassword())
        );

        user.setRole(userDTO.getRole());

        userRepository.save(user);

        return "User registered successfully";
    }

    @Override
    public String loginUser(UserDTO userDTO) {

        User user = userRepository.findByUsername(userDTO.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        boolean passwordMatches =
                passwordEncoder.matches(
                        userDTO.getPassword(),
                        user.getPassword()
                );

        if (passwordMatches) {

           return jwtUtil.generateToken(
        user.getUsername()
);
        }

        return "Invalid credentials";
    }
}