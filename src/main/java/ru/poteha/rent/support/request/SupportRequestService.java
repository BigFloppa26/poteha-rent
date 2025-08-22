package ru.poteha.rent.support.request;

import ru.poteha.rent.support.request.model.SupportRequestCreate;
import ru.poteha.rent.support.request.model.SupportRequestShort;

import java.util.UUID;

public interface SupportRequestService {

    SupportRequestShort createSupportRequest(SupportRequestCreate supportRequest, UUID userId);
}
