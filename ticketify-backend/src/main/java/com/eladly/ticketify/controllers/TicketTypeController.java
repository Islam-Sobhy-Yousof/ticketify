package com.eladly.ticketify.controllers;

import com.eladly.ticketify.services.TicketService;
import com.eladly.ticketify.services.TicketTypeService;
import com.eladly.ticketify.utils.JwtServiceUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import static com.eladly.ticketify.utils.JwtServiceUtil.getUserUUID;

@RestController
@RequestMapping("/events/{eventId}/ticket-types")
@RequiredArgsConstructor
public class TicketTypeController {
    private final TicketTypeService ticketTypeService;
    @PostMapping("/{ticketTypeId}/tickets")
    public ResponseEntity<Void> purchaseTicket(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID ticketTypeId
            ){

        ticketTypeService.purchaseTicket(getUserUUID(jwt),ticketTypeId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
