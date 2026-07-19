package com.eladly.ticketify.domain.entities;

import com.eladly.ticketify.domain.enums.QRCodeStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "qr_codes")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class QRCode extends BaseEntity {


    @Id
    @Column(name = "id",nullable = false,updatable = false)
    private UUID id;


    @Column(name = "status",nullable = false)
    @Enumerated(EnumType.STRING)
    private QRCodeStatusEnum status;


    @Column(name = "value",nullable = false)
    private String value;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;


}
