package com.example.PathForge.auth;

import com.example.PathForge.dto.ApiResponse;
import com.example.PathForge.dto.LoginRequest;
import com.example.PathForge.dto.SignupRequest;
import com.example.PathForge.user.User;
import com.example.PathForge.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public ApiResponse signup(SignupRequest request) {

        if(userRepository
                .findByEmail(request.getEmail())
                .isPresent()) {

            return new ApiResponse(
                    false,
                    "Email already exists"
            );
        }

        User user = new User(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getLeetcodeUsername(),
                request.getPlatform()
                
        );

        userRepository.save(user);

        return new ApiResponse(
                true,
                "Signup successful"
        );
    }

    public ApiResponse login(LoginRequest request) {

    User user = userRepository
            .findByEmail(request.getEmail())
            .orElse(null);

    if(user == null) {
        return new ApiResponse(
                false,
                "User not found"
        );
    }

    if(!user.getPassword()
            .equals(request.getPassword())) {

        return new ApiResponse(
                false,
                "Invalid password"
        );
    }

    return new ApiResponse(
        true,
        "Login successful",
        user.getPlatform()
);
}
}