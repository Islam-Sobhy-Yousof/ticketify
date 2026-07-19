package com.eladly.ticketify.domain.entities;


import com.eladly.ticketify.domain.enums.TicketStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tickets")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Ticket extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",nullable = false, updatable = false)
    private UUID id;

    @Column(name = "status",nullable = false)
    @Enumerated(EnumType.STRING)
    private TicketStatusEnum status;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_type_id")
    private TicketType ticketType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchaser_id")
    private User purchaser;

    @Builder.Default
    @OneToMany(mappedBy = "ticket",cascade = CascadeType.ALL) //TODO: adjust later
    private List<QRCode> qrCodes = new ArrayList<>();



    @Builder.Default
    @OneToMany(mappedBy = "ticket",cascade = CascadeType.ALL)
    private List<TicketValidation> ticketValidations = new ArrayList<>();


}
