package ru.poteha.rent.reserved.reserve.portable.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.context.web.annotation.AuthenticationRoles;
import ru.poteha.rent.reserved.reserve.ReserveMapper;
import ru.poteha.rent.reserved.reserve.ReserveService;
import ru.poteha.rent.reserved.reserve.model.*;
import ru.poteha.rent.reserved.reserve.model.ReserveModify.ReserveEvaluate;
import ru.poteha.rent.reserved.reserve.model.ReserveShort.ReserveByDateShort;
import ru.poteha.rent.user.model.Role;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/reserve")
@RequiredArgsConstructor
public class ReserveController {
    private final ReserveService reserveService;
    private final ReserveMapper reserveMapper;

    @ApiOperation(
            method = RequestMethod.GET,
            description = "Список",
            tags = "Аренда"
    )
    PagedModel<@NonNull ReserveShort> search(@ParameterObject ReserveSearch search,
                                             @AuthenticationRoles List<Role> roles,
                                             @AuthenticationPrincipal UUID userId,
                                             @ParameterObject Pageable page) {
        reserveMapper.updateSearch(search, roles, userId);
        return new PagedModel<>(reserveService.searchBy(search, page));
    }

    @ApiOperation(
            path = "/map",
            method = RequestMethod.GET,
            description = "Карта бронирования",
            tags = "Аренда"
    )
    List<ReserveByDateShort> search(@ParameterObject ReserveSearch search,
                                    @AuthenticationRoles List<Role> roles,
                                    @AuthenticationPrincipal UUID userId,
                                    @ParameterObject Sort sort) {
        reserveMapper.updateSearch(search, roles, userId);
        return reserveService.searchBy(search, sort);
    }

    @ApiOperation(
            method = RequestMethod.POST,
            description = "Создание бронирования",
            tags = "Аренда"
    )
    ReserveDetail createReserve(@RequestBody @Valid ReserveCreate reserve,
                                @AuthenticationPrincipal UUID userId) {
        return reserveService.createReserve(reserve, userId);
    }

    @ApiOperation(
            path = "/{id}/confirmed",
            method = RequestMethod.PUT,
            description = "Подтверждение бронирования",
            tags = "Аренда",
            authorize = "hasAuthority('OWNER')"
    )
    void confirmedReserve(@PathVariable UUID id, @AuthenticationPrincipal UUID userId) {
        reserveService.verifyAndConfirm(id, userId);
    }

    @ApiOperation(
            path = "/{id}/canceled",
            method = RequestMethod.PUT,
            description = "Отмена бронирования",
            tags = "Аренда",
            authorize = "hasAuthority('OWNER')"
    )
    void canceledReserve(@PathVariable UUID id, @AuthenticationPrincipal UUID userId) {
        reserveService.verifyAndCanceled(id, userId);
    }

    @ApiOperation(
            path = "/{id}/evaluate",
            method = RequestMethod.PUT,
            description = "Оценить бронь",
            tags = "Аренда"
    )
    void evaluate(@PathVariable UUID id, @ParameterObject @RequestBody @Valid ReserveEvaluate request) {
        reserveService.evaluate(id, request);
    }
}
