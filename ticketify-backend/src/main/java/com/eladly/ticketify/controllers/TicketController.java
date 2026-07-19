package com.eladly.ticketify.controllers;


import com.eladly.ticketify.domain.dto.response.GetTicketResponseDto;
import com.eladly.ticketify.domain.dto.response.ListTicketResponseDto;
import com.eladly.ticketify.domain.entities.QRCode;
import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.mappers.TicketMapper;
import com.eladly.ticketify.services.QRCodeService;
import com.eladly.ticketify.services.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

import static com.eladly.ticketify.utils.JwtServiceUtil.getUserUUID;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    private final QRCodeService qrCodeService;
    private final TicketMapper ticketMapper;

    @GetMapping
    public Page<ListTicketResponseDto> getTicket(
            @AuthenticationPrincipal Jwt jwt,
            Pageable pageable
    ){
       return ticketService.listTickets(getUserUUID(jwt),pageable)
               .map(ticketMapper::toListTicketResponseDto);
    }

    @GetMapping("/{ticketId}")
    public ResponseEntity<GetTicketResponseDto> getTicket(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID ticketId
    ){
        Ticket ticketById = ticketService.getTicketById(ticketId, getUserUUID(jwt));
        return ResponseEntity.ok(ticketMapper.toGetTicketResponseDto(ticketById));
    }

    @GetMapping("/{ticketId}/qr-codes")
    public ResponseEntity<byte[]> getQrcode(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID ticketId
    ){
        QRCode storedTicketQRCode = qrCodeService.getQRCodeByTicketAndPurchaser(ticketId, getUserUUID(jwt));
        byte[] qrCodeBytes = qrCodeService.generateQRCodeImage(storedTicketQRCode.getValue());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setContentLength(qrCodeBytes.length);
        return ResponseEntity
                .ok()
                .headers(headers)
                .body(qrCodeBytes);
    }
}
