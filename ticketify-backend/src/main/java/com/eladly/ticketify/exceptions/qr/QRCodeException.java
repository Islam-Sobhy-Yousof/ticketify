package com.eladly.ticketify.exceptions.qr;

import com.eladly.ticketify.exceptions.EventTicketExceptions;

public class QRCodeException extends EventTicketExceptions {
    public QRCodeException() {
    }

    public QRCodeException(String message) {
        super(message);
    }

    public QRCodeException(String message, Throwable cause) {
        super(message, cause);
    }

    public QRCodeException(Throwable cause) {
        super(cause);
    }

    public QRCodeException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
