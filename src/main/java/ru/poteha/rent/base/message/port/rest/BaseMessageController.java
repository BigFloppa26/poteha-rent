package ru.poteha.rent.base.message.port.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import ru.poteha.rent.base.message.BaseMessageService;
import ru.poteha.rent.base.message.model.BaseMessageShort;
import ru.poteha.rent.context.web.annotation.ApiOperation;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
public class BaseMessageController {
    private final BaseMessageService baseMessageService;

    @ApiOperation(
            path = "/{baseId}/message",
            method = RequestMethod.GET,
            description = "",
            tags = "Лодочная база"
    )
    PagedModel<BaseMessageShort> messageByBaseId(@PathVariable UUID baseId, @ParameterObject Pageable page) {
        return new PagedModel<>(baseMessageService.getByBaseId(baseId, page));
    }
}
