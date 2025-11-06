package ru.poteha.rent.reserved.reserve.port.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.context.web.annotation.ApiOperation;
import ru.poteha.rent.context.web.annotation.AuthenticationRoles;
import ru.poteha.rent.reserved.reserve.ReserveMapper;
import ru.poteha.rent.reserved.reserve.ReserveService;
import ru.poteha.rent.reserved.reserve.model.ReserveCreate;
import ru.poteha.rent.reserved.reserve.model.ReserveDetail;
import ru.poteha.rent.reserved.reserve.model.ReserveSearch;
import ru.poteha.rent.reserved.reserve.model.ReserveShort;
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
            description = "",
            tags = "Аренда"
    )
    PagedModel<ReserveShort> search(@ParameterObject ReserveSearch search,
                                    @AuthenticationRoles List<Role> roles,
                                    @AuthenticationPrincipal UUID userId,
                                    @ParameterObject Pageable page) {
        reserveMapper.updateSearch(search, roles, userId);
        return new PagedModel<>(reserveService.searchBy(search, page));
    }

    @ApiOperation(
            method = RequestMethod.POST,
            description = "",
            tags = "Аренда"
    )
    ReserveDetail createReserve(@RequestBody @Valid ReserveCreate reserve,
                                @AuthenticationPrincipal UUID userId) {
        return reserveService.createReserve(reserve, userId);
    }

}
