package ru.poteha.rent.support.request;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.support.request.impl.jpa.SupportRequest;

import java.util.UUID;

public interface SupportRequestRepository extends JpaRepository<SupportRequest, UUID> {
    Page<SupportRequest> findByAuthorId(UUID authorId, Pageable pageable);
}
