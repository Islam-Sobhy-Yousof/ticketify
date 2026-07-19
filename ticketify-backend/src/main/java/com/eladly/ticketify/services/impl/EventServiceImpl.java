package com.eladly.ticketify.services.impl;

import com.eladly.ticketify.domain.enums.EventStatusEnum;
import com.eladly.ticketify.domain.requests.CreateEventRequest;
import com.eladly.ticketify.domain.entities.Event;
import com.eladly.ticketify.domain.entities.TicketType;
import com.eladly.ticketify.domain.entities.User;
import com.eladly.ticketify.domain.requests.UpdateEventRequest;
import com.eladly.ticketify.domain.requests.UpdateTicketTypeRequest;
import com.eladly.ticketify.exceptions.event.EventNotFoundException;
import com.eladly.ticketify.exceptions.tickettype.TicketTypeNotFoundException;
import com.eladly.ticketify.repositories.EventRepository;
import com.eladly.ticketify.services.EventService;
import com.eladly.ticketify.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final UserService userService;

    @Override
    @Transactional
    public Event createEvent(UUID organizerId, CreateEventRequest event) {
        User organizer = userService.findById(organizerId);

        Event eventToCreate = Event.builder()
                .name(event.getName())
                .start(event.getStart())
                .end(event.getEnd())
                .salesStart(event.getSalesStart())
                .salesEnd(event.getSalesEnd())
                .venue(event.getVenue())
                .status(event.getStatus())
                .organizer(organizer)
                .build();

        List<TicketType> ticketTypes = event.getTicketTypes().stream()
                .map((type) -> {
                    TicketType ticketType = TicketType.builder()
                            .name(type.getName())
                            .description(type.getDescription())
                            .totalAvailable(type.getTotalAvailable())
                            .price(type.getPrice())
                            .event(eventToCreate)
                            .build();
                    return ticketType;
                })
                .toList();
        eventToCreate.setTicketTypes(ticketTypes);

        return eventRepository.save(eventToCreate);
    }

    @Override
    public Page<Event> listAllEvents(UUID organizerId, Pageable pageable) {
        Page<UUID> ids = eventRepository.findEventsIdsByOrganizerId(organizerId,pageable);
        List<Event> events = eventRepository.findEventsWithTicketsType(ids.getContent());

        return new PageImpl<>(events,pageable,ids.getTotalElements());
    }

    @Override
    public Event getEventForOrganizer(UUID eventId, UUID organizerId) {
        return eventRepository.findByIdAndOrganizerId(eventId,organizerId)
                .orElseThrow(() -> new EventNotFoundException(String.format("Event with id %s wasn't found",eventId)));

    }

    @Override
    @Transactional
    public Event updateEventForOrganizer(UUID eventId, UUID organizerId, UpdateEventRequest event) {

        Event dbEvent = eventRepository.findByIdAndOrganizerId(eventId,organizerId)
                .orElseThrow(() -> new EventNotFoundException(String.format("Event with id %s wasn't found", eventId)));

        dbEvent.setName(event.getName());
        dbEvent.setStart(event.getStart());
        dbEvent.setEnd(event.getEnd());
        dbEvent.setSalesStart(event.getSalesStart());
        dbEvent.setSalesEnd(event.getSalesEnd());
        dbEvent.setVenue(event.getVenue());
        dbEvent.setStatus(event.getStatus());

       Set<UUID> requestTicketTypeIds =  event.getTicketTypes().stream()
                .map(UpdateTicketTypeRequest::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

       dbEvent.getTicketTypes().removeIf(
               ticketType -> !requestTicketTypeIds.contains(ticketType.getId())
       );

       Map<UUID,TicketType> existingTicketTypes = dbEvent.getTicketTypes().stream()
               .collect(Collectors.toMap(TicketType::getId, Function.identity()));

       for(UpdateTicketTypeRequest ticketType : event.getTicketTypes()){
           if(ticketType.getId() == null){
              TicketType toSaveTicketType = TicketType.builder()
                      .name(ticketType.getName())
                      .description(ticketType.getDescription())
                      .totalAvailable(ticketType.getTotalAvailable())
                      .price(ticketType.getPrice())
                      .event(dbEvent)
                      .build();
              dbEvent.getTicketTypes().add(toSaveTicketType);
           }else if (existingTicketTypes.containsKey(ticketType.getId())){
               //update the exiting one
               TicketType existingTicketType = existingTicketTypes.get(ticketType.getId());
               existingTicketType.setName(ticketType.getName());
               existingTicketType.setDescription(ticketType.getDescription());
               existingTicketType.setTotalAvailable(ticketType.getTotalAvailable());
               existingTicketType.setPrice(ticketType.getPrice());

           }else {
               throw new TicketTypeNotFoundException(
                       String.format("Ticket type with id %s was not found",ticketType.getId())
               );
           }
       }

       return dbEvent;
    }

    @Override
    @Transactional
    public void deleteEventForOrganizer(UUID eventId, UUID organizerId) {
        //make sure that this event already exists
        Event dbEvent = eventRepository.findByIdAndOrganizerId(eventId,organizerId)
                .orElseThrow(() -> new EventNotFoundException("Event was not found"));

        //delete the event and make sure it's children are deleted too
        eventRepository.delete(dbEvent);
    }

    @Override
    public Page<Event> listAllPublishedEvents(Pageable pageable) {

        Page<UUID> publishedEventsIds = eventRepository.findPublishedEventsIds(EventStatusEnum.PUBLISHED,pageable);

        List<Event> publishedEvents = eventRepository.findPublishedEventsList(publishedEventsIds.getContent());
        return new PageImpl<>(publishedEvents,pageable,publishedEventsIds.getTotalElements());
    }

    @Override
    public Event getPublishedEvent(UUID eventId) {

        return eventRepository.getPublishedEventById(eventId, EventStatusEnum.PUBLISHED)
                .orElseThrow(() -> new EventNotFoundException(
                        String.format("Event with id %s wasn't found",eventId)
                ));
    }
}
