package com.eladly.ticketify.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "ticket_types")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TicketType extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "description",nullable = false)
    private String description;

    @Column(name = "total_available")
    private Integer totalAvailable;

    @Column(name = "price",nullable = false)
    private Double price;


    @ManyToOne(fetch = FetchType.LAZY)//TODO: adjust later
    @JoinColumn(name = "event_id")
    private Event event;

    @Builder.Default
    @OneToMany(mappedBy = "ticketType")
    private List<Ticket> tickets = new ArrayList<>();

}
