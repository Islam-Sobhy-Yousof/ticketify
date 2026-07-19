package com.eladly.ticketify.repositories;

import com.eladly.ticketify.domain.entities.TicketType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface TicketTypeRepository extends JpaRepository<TicketType, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(
            "select tt from TicketType tt where tt.id = :ticketTypeId"
    )
    Optional<TicketType> findByIdLock(@Param("ticketTypeId") UUID ticketTypeId);
}
