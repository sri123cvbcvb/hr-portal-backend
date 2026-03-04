package com.sriram.dto;

import com.sriram.authenticationservice.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {

    @Email
    @NotNull
    private String email;

    @NotNull
    private Role role;
}