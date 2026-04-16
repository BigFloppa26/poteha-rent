package ru.poteha.rent.base.base.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Metrics;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Set;

@Getter
@Setter
public class BaseSearch {

    private static final GeometryFactory GEOMETRY_FACTORY = new GeometryFactory();

    @NotNull
    @DecimalMin("-90.0")
    @DecimalMax("90.0")
    private Double latitude;
    @NotNull
    @DecimalMin("-180.0")
    @DecimalMax("180.0")
    private Double longitude;
    @NotNull
    @Positive
    private Double value;
    @NotNull
    private Metrics metric;

    private Set<DayOfWeek> workingDay = Set.of(DayOfWeek.values());
    private LocalTime startTime = LocalTime.of(0, 0);
    private LocalTime endTime = LocalTime.of(23, 59, 59);
    private boolean hasPhoto;

    public Point getPoint() {
        var point = GEOMETRY_FACTORY.createPoint(new Coordinate(this.longitude, this.latitude));
        point.setSRID(4326);
        return point;
    }

    public Distance getDistance() { return new Distance(this.value, this.metric); }
}
