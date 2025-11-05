package ru.poteha.rent.base.message.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BaseMessageCreate {
    private String message;
    private boolean hidden;
}
