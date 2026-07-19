package com.eladly.ticketify.exceptions.tickettype;

import com.eladly.ticketify.exceptions.EventTicketExceptions;

public class TicketTypeException extends EventTicketExceptions {
    public TicketTypeException() {
    }

    public TicketTypeException(String message) {
        super(message);
    }

    public TicketTypeException(String message, Throwable cause) {
        super(message, cause);
    }

    public TicketTypeException(Throwable cause) {
        super(cause);
    }

    public TicketTypeException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
