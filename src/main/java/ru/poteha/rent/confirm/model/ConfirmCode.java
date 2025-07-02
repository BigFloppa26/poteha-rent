package ru.poteha.rent.confirm.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ConfirmCode {
    private UUID id;
    private String code;
}
