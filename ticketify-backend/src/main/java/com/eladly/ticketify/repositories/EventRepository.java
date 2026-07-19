package com.eladly.ticketify.repositories;

import com.eladly.ticketify.domain.entities.Event;
import com.eladly.ticketify.domain.enums.EventStatusEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {

    @Query(
            "select e.id from Event e where e.organizer.id = :organizerId"
    )

   Page<UUID> findEventsIdsByOrganizerId(@Param("organizerId") UUID organizerId,Pageable pageable);

    @Query(
            "select e from Event e left join fetch e.ticketTypes where e.id in :ids"
    )
    List<Event> findEventsWithTicketsType(@Param("ids") List<UUID> ids);


    @Query(
            "select e from Event e left join fetch e.ticketTypes where e.id = :eventId and e.organizer.id = :organizerId"
    )
    Optional<Event> findByIdAndOrganizerId(@Param("eventId") UUID eventId,@Param("organizerId")UUID organizerId);



    @Query(
            "select e.id from Event e where e.status = :status"
    )
    Page<UUID> findPublishedEventsIds(@Param("status") EventStatusEnum status, Pageable pageable);


    @Query(
            "select e from Event e where e.id in :ids"
    )
    List<Event> findPublishedEventsList(@Param("ids") List<UUID> ids);


    @Query(
            "select e from Event e left join fetch e.ticketTypes where e.id = :eventId and e.status = :status "
    )
    Optional<Event> getPublishedEventById(@Param("eventId") UUID eventId,@Param("status") EventStatusEnum status);

}
