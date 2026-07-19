package com.eladly.ticketify.mappers;

import com.eladly.ticketify.domain.dto.response.GetTicketResponseDto;
import com.eladly.ticketify.domain.dto.response.ListTicketResponseDto;
import com.eladly.ticketify.domain.dto.response.ListTicketTicketTypeResponseDto;
import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface TicketMapper {
    ListTicketTicketTypeResponseDto toListTicketTicketTypeResponseDto(TicketType ticketType);
    ListTicketResponseDto toListTicketResponseDto(Ticket ticket);


    @Mapping(target = "price",source = "ticket.ticketType.price")
    @Mapping(target = "description",source = "ticket.ticketType.description")
    @Mapping(target = "eventVenue",source = "ticket.ticketType.event.venue")
    @Mapping(target = "eventName",source = "ticket.ticketType.event.name")
    @Mapping(target = "eventStart",source = "ticket.ticketType.event.start")
    @Mapping(target = "eventEnd",source = "ticket.ticketType.event.end")

    GetTicketResponseDto toGetTicketResponseDto(Ticket ticket);
}
