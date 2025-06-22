package ru.poteha.rent.auth.model;

import lombok.Getter;
import lombok.Setter;
import ru.poteha.rent.user.model.Role;

import java.util.List;

@Setter
@Getter
public class AuthToken {
    private String accessToken;
    private String refreshToken;
    private List<Role> roles;
    private String tokenType;
    private long expiresIn;
}
