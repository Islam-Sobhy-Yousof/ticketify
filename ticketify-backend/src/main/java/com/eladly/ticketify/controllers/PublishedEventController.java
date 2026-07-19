package com.eladly.ticketify.controllers;


import com.eladly.ticketify.domain.dto.response.GetPublishedEventResponseDto;
import com.eladly.ticketify.domain.dto.response.ListPublishedEventsResponseDto;
import com.eladly.ticketify.domain.entities.Event;
import com.eladly.ticketify.mappers.EventMapper;
import com.eladly.ticketify.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/published-events")
@RequiredArgsConstructor
public class PublishedEventController {
    private final EventMapper eventMapper;
    private final EventService eventService;


    @GetMapping
    public ResponseEntity<Page<ListPublishedEventsResponseDto>> getPublishedEvents(
            Pageable pageable
    ){
        Page<Event> publishedEvents = eventService.listAllPublishedEvents(pageable);
        return ResponseEntity.ok(
                publishedEvents.map(eventMapper::toPublishedEventResponseDto)
        );
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<GetPublishedEventResponseDto> getPublishedEvent(
            @PathVariable String eventId
    ){
        UUID eventUUID = UUID.fromString(eventId);
        Event publishedEvent = eventService.getPublishedEvent(eventUUID);
        return ResponseEntity.ok(
                eventMapper.toGetPublishedEventResponseDto(publishedEvent)
        );
    }

}
