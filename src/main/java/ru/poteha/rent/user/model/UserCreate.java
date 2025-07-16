package ru.poteha.rent.user.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserCreate {
    @Email
    @NotBlank
    private String email;
    @NotBlank
    private String password;
}
