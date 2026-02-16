package ru.poteha.rent.reserved.reserve.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import ru.poteha.rent.base.base.impl.jpa.Base;
import ru.poteha.rent.boats.boat.impl.jpa.Boat;
import ru.poteha.rent.boats.option.impl.jpa.BoatOption;
import ru.poteha.rent.reserved.reserve.ReserveMapper;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;
import ru.poteha.rent.reserved.reserve.impl.jpa.ReserveObject;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveCreate.*;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.*;
import ru.poteha.rent.user.impl.jpa.User;
import ru.poteha.rent.user.model.Role;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Stream;

@Slf4j
@Component
@RequiredArgsConstructor
class ReserveMappers implements ReserveMapper {

    private final EntityManager entityManager;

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
        target.setStart(reserve.getStartReserve());
        target.setEnd(reserve.getEndReserve());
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

    ReserveByDateShort toReserveByDateShort(LocalDate date, Set<ReserveByTimeShort> reserves) {
        var target = new ReserveByDateShort();
        target.setDayOfWeek(date.getDayOfWeek());
        target.setReserves(reserves);
        target.setDate(date);
        return target;
    }

    ReserveByTimeShort toReserveByTimeShort(LocalDate date, Reserve reserve) {
        var target = new ReserveByTimeShort();
        target.setId(reserve.getId());
        if (reserve.getStartReserve().toLocalDate() == date)
            target.setStartTime(reserve.getStartReserve().toLocalTime());
        if (reserve.getStartReserve().toLocalDate().isBefore(date))
            target.setStartTime(LocalTime.MIN);

        if (reserve.getEndReserve().toLocalDate() == date)
            target.setEndTime(reserve.getEndReserve().toLocalTime());
        if (reserve.getEndReserve().toLocalDate().isAfter(date))
            target.setEndTime(LocalTime.MAX);
        return target;
    }

    List<ReserveByDateShort> mapToList(Map<LocalDate, SortedSet<ReserveByTimeShort>> map) {
        var target = new ArrayList<ReserveByDateShort>();
        map.forEach((date, reserves) -> target.add(toReserveByDateShort(date, reserves)));
        return target;
    }

    Stream<LocalDate> datesUntil(ReserveSearch search) {
        return search.getStartDate().toLocalDate().datesUntil(search.getEndDate().toLocalDate());
    }

    Stream<LocalDate> datesUntil(Reserve reserve) {
        return reserve.getStartReserve().toLocalDate().datesUntil(reserve.getEndReserve().toLocalDate());
    }

    Reserve fromCreate(ReserveCreate create, UUID userId) {
        var reserve = new Reserve();
        reserve.setStartReserve(create.getStartReserve());
        reserve.setEndReserve(create.getEndReserve());
        reserve.setStatus(ReserveStatus.PENDING);
        reserve.setRenter(entityManager.getReference(User.class, userId));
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
