package com.eladly.ticketify.repositories;

import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.domain.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    int countByTicketTypeId(UUID typeId);

    @Query(
            "select t.id from Ticket t where t.purchaser.id = :purchaserId"
    )
    Page<UUID> findPurchaserTicketIds(@Param("purchaserId") UUID purchaserId,Pageable pageable);

    @Query(
            "select t from Ticket t left join fetch t.ticketType where t.id in :ids"
    )
    List<Ticket> findTicketsByIds(@Param("ids") List<UUID> ids);

    @Query(
            "select t from Ticket t " +
            "left join fetch t.ticketType tt " +
            "left join fetch tt.event e " +
            "where t.id = :ticketId and t.purchaser.id = :purchaserId"
    )
    Optional<Ticket> findTicketById(@Param("ticketId") UUID ticketId,@Param("purchaserId") UUID purchaserId);

}
