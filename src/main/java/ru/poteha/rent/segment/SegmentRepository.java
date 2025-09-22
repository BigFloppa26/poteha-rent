package ru.poteha.rent.segment;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.poteha.rent.segment.impl.jpa.Segment;

import java.util.UUID;

public interface SegmentRepository extends JpaRepository<Segment, UUID> {
}
