package com.eladly.ticketify.services;

import com.eladly.ticketify.domain.requests.UpdateEventRequest;
import com.eladly.ticketify.domain.requests.CreateEventRequest;
import com.eladly.ticketify.domain.entities.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface EventService {

    Event createEvent(UUID organizerId, CreateEventRequest event);

    Page<Event> listAllEvents(UUID organizerId, Pageable pageable);

    Event getEventForOrganizer(UUID eventId,UUID organizerId);

    Event updateEventForOrganizer(UUID eventId, UUID organizerId, UpdateEventRequest event);

    void deleteEventForOrganizer(UUID eventId,UUID organizerId);

    Page<Event> listAllPublishedEvents(Pageable pageable);

    Event getPublishedEvent(UUID eventId);
}
