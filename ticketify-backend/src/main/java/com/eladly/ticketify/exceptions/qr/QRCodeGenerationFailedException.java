package com.eladly.ticketify.exceptions.qr;

public class QRCodeGenerationFailedException  extends QRCodeException{
    public QRCodeGenerationFailedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public QRCodeGenerationFailedException(Throwable cause) {
        super(cause);
    }

    public QRCodeGenerationFailedException(String message, Throwable cause) {
        super(message, cause);
    }

    public QRCodeGenerationFailedException(String message) {
        super(message);
    }

    public QRCodeGenerationFailedException() {
    }
}
