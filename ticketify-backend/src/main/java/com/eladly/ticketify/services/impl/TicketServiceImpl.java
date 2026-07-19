package com.eladly.ticketify.services.impl;

import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.domain.entities.User;
import com.eladly.ticketify.exceptions.ticket.TicketNotFoundException;
import com.eladly.ticketify.repositories.TicketRepository;
import com.eladly.ticketify.services.TicketService;
import com.eladly.ticketify.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;

    @Override
    public Ticket save(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public int countTypesOfTicket(UUID typeId) {
        return ticketRepository.countByTicketTypeId(typeId);
    }

    @Override
    public Page<Ticket> listTickets(UUID userId, Pageable pageable) {
        Page<UUID> ids = ticketRepository.findPurchaserTicketIds(userId,pageable);
        List<Ticket> ticketsByIds = ticketRepository.findTicketsByIds(ids.getContent());
        return new PageImpl(ticketsByIds,pageable,ids.getTotalElements());
    }

    @Override
    public Ticket getTicketById(UUID ticketId, UUID purchaserId) {
        return ticketRepository.findTicketById(ticketId,purchaserId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
    }
}
