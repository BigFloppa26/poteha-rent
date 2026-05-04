package ru.poteha.rent.base.base.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.geo.Point;
import ru.poteha.rent.base.base.impl.jpa.WorkHours;
import ru.poteha.rent.base.favorite.impl.jpa.BaseFavorite;
import ru.poteha.rent.base.message.impl.jpa.BaseMessage;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Setter
@Getter
public class BaseDetail {
    private UUID id;

    private LocalDateTime created;

    private WorkHours monday;
    private WorkHours tuesday;
    private WorkHours wednesday;
    private WorkHours thursday;
    private WorkHours friday;
    private WorkHours saturday;
    private WorkHours sunday;

    private Point point;
    private String address;
    private String phoneNumber;

    private List<String> photos;
    private String description;
    private String name;

    private UUID ownerId;

    private Set<BaseMessage> messages;

    private Set<BaseFavorite> favorites;
}
