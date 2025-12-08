package ru.poteha.rent.reserved.reserve.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.base.base.impl.jpa.WorkHours;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;
import ru.poteha.rent.reserved.reserve.ReserveMapper;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.reserved.reserve.impl.jpa.ReserveObject;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveCreate.*;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;
import ru.poteha.rent.user.model.Role;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Stream;

@Slf4j
@Component
@RequiredArgsConstructor
class ReserveMappers implements ReserveMapper {
    @Override
    public void updateSearch(ReserveSearch search, List<Role> userRoles, UUID userId) {
        if (userRoles.contains(Role.RENTER) && userRoles.size() == 1) {
            search.setRenterId(userId);
        }
        if (userRoles.contains(Role.OWNER) && userRoles.size() > 1) {
            search.setOwnerId(userId);
        }
    }

    @Override
    public ReserveShort toShort(Reserve reserve) {
        var target = new ReserveShort();
        target.setId(reserve.getId());
        target.setStartTime(reserve.getStartReserve().toLocalTime());
        target.setEndTime(reserve.getEndReserve().toLocalTime());
        return target;
    }

    @Override
    public ReserveDetail toDetail(Reserve reserve) {
        var target = new ReserveDetail();
        target.setId(reserve.getId());
        target.setStatus(reserve.getStatus());
        target.setCreated(reserve.getCreated());
        target.setModified(reserve.getModified());
        target.setStartReserve(reserve.getStartReserve());
        target.setEndReserve(reserve.getEndReserve());
        return target;
    }

    @Override
    public ReserveByDateShort toReserveByDateShort(LocalDate date, List<Reserve> reserves, WorkHours workHours) {
        var target = new ReserveByDateShort();
        target.setDate(date);
        target.setDayOfWeek(date.getDayOfWeek());

        if (reserves != null && !reserves.isEmpty()) {
            List<ReserveShort> reserveShorts = new ArrayList<>();
            reserves.forEach(reserveShort -> reserveShorts.add(toShort(reserveShort)));
            target.setReserve(reserveShorts);
        }
        return target;
    }

    Stream<LocalDate> datesUntil(Reserve reserve) {
        return reserve.getStartReserve().toLocalDate().datesUntil(reserve.getEndReserve().toLocalDate());
    }

    Reserve fromCreate(ReserveCreate create) {
        var reserve = new Reserve();
        reserve.setStartReserve(create.getStartReserve());
        reserve.setEndReserve(create.getEndReserve());
        reserve.setStatus(ReserveStatus.PENDING);
        return reserve;
    }

    void updateReserve(Reserve reserve, Base base) {
        reserve.setBase(base);
    }

    void updateReserve(Reserve reserve, Boat boat, ReserveCreateBoat createBoat) {
        var object = new ReserveObject();
        object.setName(boat.getName());
        object.setBoat(boat);
        updateReserve(reserve, object);
    }

    void updateReserve(Reserve reserve, BoatOption option, ReserveCreateOption createOption) {
        if (createOption == null || !option.getId().equals(createOption.getId())) return;

        var object = new ReserveObject();
        object.setName(option.getName());
        object.setOption(option);
        updateReserve(reserve, object);
    }

    Map<UUID, ReserveCreateBoat> mapCreateBoat(Collection<ReserveCreateBoat> boats) {
        var map = new HashMap<UUID, ReserveCreateBoat>();
        boats.forEach(boat -> map.put(boat.getId(), boat));
        return map;
    }

    Map<UUID, ReserveCreateOption> mapCreateOptions(Collection<ReserveCreateBoat> boats) {
        var map = new HashMap<UUID, ReserveCreateOption>();
        boats.forEach(boat -> putIfPresent(map, boat.getOptions()));
        return map;
    }

    private void putIfPresent(Map<UUID, ReserveCreateOption> map, List<ReserveCreateOption> options) {
        if (options != null) for (var option : options)
            map.put(option.getId(), option);
    }

    private void updateReserve(Reserve reserve, ReserveObject reserveObject) {
        reserve.getObjects().add(reserveObject);
    }
}
