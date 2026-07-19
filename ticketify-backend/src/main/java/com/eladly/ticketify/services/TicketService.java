package com.eladly.ticketify.services;

import com.eladly.ticketify.domain.entities.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TicketService {
    Ticket save(Ticket ticket);
    int countTypesOfTicket(UUID typeId);

    Page<Ticket> listTickets(UUID userId, Pageable pageable);

    Ticket getTicketById(UUID ticketId,UUID purchaserId);
}
