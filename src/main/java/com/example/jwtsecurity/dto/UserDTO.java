package com.example.jwtsecurity.dto;

import lombok.*;

@Setter
@Getter
@Data
public class UserDTO {
    private String username;
    private String password;
    private String email;
    private String role;
}
