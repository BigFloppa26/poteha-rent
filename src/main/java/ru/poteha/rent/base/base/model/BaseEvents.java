package ru.poteha.rent.base.base.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
public class BaseEvents {

    @Getter
    @Setter
    @AllArgsConstructor
    public static class RatingUpdateEvent {
        private UUID baseId;
    }
}