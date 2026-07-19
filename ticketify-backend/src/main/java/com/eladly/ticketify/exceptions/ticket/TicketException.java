package com.eladly.ticketify.exceptions.ticket;

import com.eladly.ticketify.exceptions.EventTicketExceptions;

public class TicketException extends EventTicketExceptions {
    public TicketException() {
    }

    public TicketException(String message) {
        super(message);
    }

    public TicketException(String message, Throwable cause) {
        super(message, cause);
    }

    public TicketException(Throwable cause) {
        super(cause);
    }

    public TicketException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
