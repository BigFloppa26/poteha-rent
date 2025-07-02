package ru.poteha.rent.user.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class UserShort {
    protected UUID id;
    protected String username;
    protected String firstName;
}
