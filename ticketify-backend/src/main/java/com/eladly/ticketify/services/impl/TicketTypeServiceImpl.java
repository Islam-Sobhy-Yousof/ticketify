package com.eladly.ticketify.services.impl;

import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.domain.entities.TicketType;
import com.eladly.ticketify.domain.entities.User;
import com.eladly.ticketify.domain.enums.TicketStatusEnum;
import com.eladly.ticketify.exceptions.tickettype.TicketTypeNotFoundException;
import com.eladly.ticketify.exceptions.tickettype.TicketTypeSoldOutException;
import com.eladly.ticketify.repositories.TicketTypeRepository;
import com.eladly.ticketify.services.QRCodeService;
import com.eladly.ticketify.services.TicketService;
import com.eladly.ticketify.services.TicketTypeService;
import com.eladly.ticketify.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class TicketTypeServiceImpl implements TicketTypeService {
    private final UserService userService;
    private final TicketService ticketService;
    private final QRCodeService qrCodeService;
    private final TicketTypeRepository ticketTypeRepository;

    @Override
    @Transactional
    public Ticket purchaseTicket(UUID userId, UUID ticketTypeId) {
        //getting purchaser
        User purchaser = userService.findById(userId);

        //get the ticket type by lock
        TicketType ticketType = findByIdLock(ticketTypeId);


        int purchasedTickets = ticketService.countTypesOfTicket(ticketTypeId);

        int totalTicketType = ticketType.getTotalAvailable();

        if(purchasedTickets + 1 > totalTicketType){
            throw new TicketTypeSoldOutException(
                    String.format("All Tickets of type %s were sold out",ticketType.getName())
            );
        }

        Ticket ticket = Ticket.builder()
                .status(TicketStatusEnum.PURCHASED)
                .ticketType(ticketType)
                .purchaser(purchaser)
                .build();

        Ticket savedTicket =  ticketService.save(ticket);
        qrCodeService.generateQRCode(savedTicket);
        ticketType.setTotalAvailable(totalTicketType - 1);
        //TODO: send ticket details email using email service


        return savedTicket;
    }

    private TicketType findByIdLock(UUID tickTypeId){

        return ticketTypeRepository.findByIdLock(tickTypeId)
                .orElseThrow(() -> new TicketTypeNotFoundException("Ticket type was not found"));
    }
}
