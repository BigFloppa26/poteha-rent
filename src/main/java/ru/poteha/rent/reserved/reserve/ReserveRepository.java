package ru.poteha.rent.reserved.reserve;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import ru.poteha.rent.reserved.reserve.impl.jpa.Reserve;

import java.util.UUID;

public interface ReserveRepository extends JpaRepository<Reserve, UUID>, JpaSpecificationExecutor<Reserve> {

}
