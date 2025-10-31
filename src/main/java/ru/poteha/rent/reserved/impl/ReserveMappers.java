package ru.poteha.rent.reserved.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.boat.object.impl.jpa.BoatObject;
import ru.poteha.rent.boat.option.impl.jpa.BoatOption;
import ru.poteha.rent.boat.point.impl.jpa.BoatPoint;
import ru.poteha.rent.reserved.ReserveMapper;
import ru.poteha.rent.reserved.impl.jpa.Reserve;
import ru.poteha.rent.reserved.impl.jpa.ReserveObject;
import ru.poteha.rent.reserved.model.ReserveCreate;
import ru.poteha.rent.reserved.model.ReserveCreate.*;
import ru.poteha.rent.reserved.model.ReserveDetail;
import ru.poteha.rent.reserved.model.ReserveDetail.*;
import ru.poteha.rent.reserved.model.ReserveSearch;
import ru.poteha.rent.reserved.model.ReserveShort;
import ru.poteha.rent.user.model.Role;

import java.util.*;
import java.util.function.Supplier;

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

    Reserve fromCreate(ReserveCreate create) {
        var reserve = new Reserve();
        reserve.setStartReserve(create.getStartReserve());
        reserve.setEndReserve(create.getEndReserve());
        return reserve;
    }

    void updateReserve(Reserve reserve, BoatPoint point) {
        reserve.setPoint(point);
    }

    void updateReserve(Reserve reserve, BoatObject boat, ReserveCreateBoat createBoat) {
        var object = new ReserveObject();
        object.setName(boat.getName());
        object.setBoat(boat);
        updateReserve(reserve, object);
    }

    void updateReserve(Reserve reserve, BoatOption option, ReserveCreateOption createOption) {
        if (createOption == null || option.getId() != createOption.getId()) return;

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
