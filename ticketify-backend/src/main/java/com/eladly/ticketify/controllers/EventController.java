package com.eladly.ticketify.controllers;


import com.eladly.ticketify.domain.dto.request.CreateEventRequestDto;
import com.eladly.ticketify.domain.dto.request.UpdateEventRequestDto;
import com.eladly.ticketify.domain.dto.response.*;
import com.eladly.ticketify.domain.entities.Event;
import com.eladly.ticketify.domain.requests.CreateEventRequest;
import com.eladly.ticketify.mappers.EventMapper;
import com.eladly.ticketify.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.eladly.ticketify.utils.JwtServiceUtil.getUserUUID;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventMapper eventMapper;
    private final EventService eventService;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto requestDto
            ){
        CreateEventRequest createEventRequest = eventMapper.fromDto(requestDto);
        UUID userId = getUserUUID(jwt);
        Event event = eventService.createEvent(userId, createEventRequest);

        CreateEventResponseDto response = eventMapper.toDto(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<ListEventResponseDto>> getEventList(
            @AuthenticationPrincipal Jwt jwt,
            Pageable pageable
    ){
        UUID userId = getUserUUID(jwt);
        Page<Event> events = eventService.listAllEvents(userId,pageable);
        return ResponseEntity.status(HttpStatus.OK).body(
                events.map(eventMapper::toListEventResponseDto)
        );
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<GetEventDetailsResponseDto> getEventDetails(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String eventId
    ){
        UUID organizerId = getUserUUID(jwt);
        UUID eventUuid = UUID.fromString(eventId);
        Event eventForOrganizer = eventService.getEventForOrganizer(eventUuid, organizerId);
        return ResponseEntity.ok(
                eventMapper.toEventDetailsResponseDto(eventForOrganizer)
        );
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<UpdateEventResponseDto> updateEventDetails(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody UpdateEventRequestDto event,
            @PathVariable String eventId
    ){
        UUID organizerId = getUserUUID(jwt);
        UUID eventUuid = UUID.fromString(eventId);
        Event updatedEvent = eventService.updateEventForOrganizer(eventUuid, organizerId,eventMapper.toUpdateEventTypeRequest(event
        ));
        return ResponseEntity.ok(
                eventMapper.toUpdateEventResponseDto(updatedEvent)
        );
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String eventId
    ){
        UUID organizerId = getUserUUID(jwt);
        UUID eventUuid = UUID.fromString(eventId);
        eventService.deleteEventForOrganizer(eventUuid,organizerId);
        return ResponseEntity.noContent().build();
    }





}
