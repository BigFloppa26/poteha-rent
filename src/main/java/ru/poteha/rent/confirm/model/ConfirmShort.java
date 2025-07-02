package ru.poteha.rent.confirm.model;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ConfirmShort {
    private UUID id;
    private String url;
    private boolean confirmed;
}
