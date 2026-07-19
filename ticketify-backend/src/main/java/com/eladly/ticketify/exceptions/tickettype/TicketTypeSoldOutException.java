package com.eladly.ticketify.exceptions.tickettype;

import com.eladly.ticketify.domain.entities.Event;
import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.domain.entities.TicketType;

import java.util.List;
import java.util.UUID;

public class TicketTypeSoldOutException extends TicketTypeException {
    public TicketTypeSoldOutException() {
    }

    public TicketTypeSoldOutException(String message) {
        super(message);
    }

    public TicketTypeSoldOutException(String message, Throwable cause) {
        super(message, cause);
    }

    public TicketTypeSoldOutException(Throwable cause) {
        super(cause);
    }

    public TicketTypeSoldOutException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
