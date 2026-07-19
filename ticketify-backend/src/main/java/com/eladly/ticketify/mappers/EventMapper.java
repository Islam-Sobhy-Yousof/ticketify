package com.eladly.ticketify.mappers;


import com.eladly.ticketify.domain.dto.request.CreateEventRequestDto;
import com.eladly.ticketify.domain.dto.request.CreateTicketTypeRequestDto;
import com.eladly.ticketify.domain.dto.request.UpdateEventRequestDto;
import com.eladly.ticketify.domain.dto.request.UpdateTicketTypeRequestDto;
import com.eladly.ticketify.domain.dto.response.*;
import com.eladly.ticketify.domain.entities.Event;
import com.eladly.ticketify.domain.entities.TicketType;
import com.eladly.ticketify.domain.requests.CreateEventRequest;
import com.eladly.ticketify.domain.requests.CreateTicketTypeRequest;
import com.eladly.ticketify.domain.requests.UpdateEventRequest;
import com.eladly.ticketify.domain.requests.UpdateTicketTypeRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring",unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);
    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);

    ListEventResponseDto toListEventResponseDto(Event event);

    ListEventTicketTypeResponseDto toDto(TicketType ticketType);

    GetEventDetailsResponseDto toEventDetailsResponseDto(Event event);
    GetTicketTypesDetailsResponseDto toTicketsTypesDetailsResponseDto(TicketType ticketType);


    UpdateTicketTypeRequest toUpdateTicketTypeRequest(UpdateTicketTypeRequestDto dto);
    UpdateEventRequest toUpdateEventTypeRequest(UpdateEventRequestDto dto);

    UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);
    UpdateEventResponseDto toUpdateEventResponseDto(Event event);

    ListPublishedEventsResponseDto toPublishedEventResponseDto(Event event);

    GetPublishedTicketTypeResponseDto toGetPublishedTicketTypeResponseDto(TicketType ticketType);

    GetPublishedEventResponseDto toGetPublishedEventResponseDto(Event event);


}
