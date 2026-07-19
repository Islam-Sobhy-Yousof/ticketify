package com.eladly.ticketify.domain.entities;


import com.eladly.ticketify.domain.enums.EventStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Event extends BaseEntity {

    @Id
    @Column(name = "id",nullable = false,updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "start_date")
    private LocalDateTime start;

    @Column(name = "end_date")
    private LocalDateTime end;

    @Column(name = "sales_start")
    private LocalDateTime salesStart;

    @Column(name = "sales_end")
    private LocalDateTime salesEnd;

    @Column(name = "venue",nullable = false)
    private String venue;

    @Column(name = "status",nullable = false)
    @Enumerated(EnumType.STRING)
    private EventStatusEnum status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id")
    private User organizer;

    @Builder.Default
    @ManyToMany(mappedBy = "attendingEvents")
    private List<User> attendees = new ArrayList<>();


    @Builder.Default
    @ManyToMany(mappedBy = "staffingEvents")
    private List<User> staff = new ArrayList<>();


    @Builder.Default
    @OneToMany(mappedBy = "event",cascade = CascadeType.ALL,orphanRemoval = true)//TODO: adjust this later
    private List<TicketType> ticketTypes = new ArrayList<>();

}
