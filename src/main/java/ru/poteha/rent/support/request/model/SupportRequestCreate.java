package ru.poteha.rent.support.request.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SupportRequestCreate {
    private String title;
    private String message;
}
