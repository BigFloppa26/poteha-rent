package ru.poteha.rent.itemstatic.feature.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FeatureShort {
    private String id;
    private boolean flag;
    private boolean required;
}
