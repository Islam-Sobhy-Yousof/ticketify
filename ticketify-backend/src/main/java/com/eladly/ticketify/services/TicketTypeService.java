package com.eladly.ticketify.services;

import com.eladly.ticketify.domain.entities.Ticket;

import java.util.UUID;

public interface TicketTypeService {

    public Ticket purchaseTicket(UUID userId,UUID ticketTypeId);
}
