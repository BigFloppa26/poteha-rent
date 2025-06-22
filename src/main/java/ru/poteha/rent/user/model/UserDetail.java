package ru.poteha.rent.user.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
public class UserDetail {
    private UUID id;
    private String username;
    private List<Role> roles;
}
