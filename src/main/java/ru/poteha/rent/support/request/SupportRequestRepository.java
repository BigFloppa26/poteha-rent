package ru.poteha.rent.support.request;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.support.request.impl.jpa.SupportRequest;
import ru.poteha.rent.support.request.model.SupportRequestStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface SupportRequestRepository extends JpaRepository<SupportRequest, UUID>, JpaSpecificationExecutor<SupportRequest> {
    List<SupportRequest> findByStatusAndModifiedAfter(SupportRequestStatus status, LocalDateTime modifiedAfter);
}
