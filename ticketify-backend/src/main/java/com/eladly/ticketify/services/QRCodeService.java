package com.eladly.ticketify.services;

import com.eladly.ticketify.domain.entities.QRCode;
import com.eladly.ticketify.domain.entities.Ticket;

import java.util.UUID;

public interface QRCodeService {

    QRCode generateQRCode(Ticket ticket);

    QRCode getQRCodeByTicketAndPurchaser(UUID ticketId,UUID purchaserId);
    byte[] generateQRCodeImage(String value) ;
}
