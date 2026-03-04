package com.sriram.authenticationservice;

import com.sriram.dto.CreateUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserModel createUser(CreateUserRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        UserModel user = new UserModel();
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setEmailVerified(false);

        return userRepository.save(user);
    }
}