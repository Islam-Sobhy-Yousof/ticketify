package com.eladly.ticketify.services.impl;

import com.eladly.ticketify.domain.entities.QRCode;
import com.eladly.ticketify.domain.entities.Ticket;
import com.eladly.ticketify.domain.enums.QRCodeStatusEnum;
import com.eladly.ticketify.exceptions.qr.QRCodeGenerationFailedException;
import com.eladly.ticketify.exceptions.qr.QRCodeNotFoundException;
import com.eladly.ticketify.repositories.QRCodeRepository;
import com.eladly.ticketify.services.QRCodeService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class QRCodeServiceImpl implements QRCodeService {
    private final QRCodeRepository qrCodeRepository;
    private final QRCodeWriter qrCodeWriter;

    @Value("${app.event.qr-code.width}")
    private  int QR_CODE_WIDTH;
    @Value("${app.event.qr-code.height}")
    private  int QR_CODE_HEIGHT;
    @Override
    public QRCode generateQRCode(Ticket ticket) {
        UUID qrCodeId = UUID.randomUUID();
        QRCode qrCode = QRCode.builder()
                .id(qrCodeId)
                .status(QRCodeStatusEnum.ACTIVE)
                .value(qrCodeId.toString())
                .ticket(ticket)
                .build();
        return qrCodeRepository.save(qrCode);
    }

    @Override
    public QRCode getQRCodeByTicketAndPurchaser(UUID ticketId, UUID purchaserId) {
        return qrCodeRepository.getQRCodeByTicketIdAndPurchaserId(ticketId,purchaserId)
                .orElseThrow(() -> new QRCodeNotFoundException("QRCode was not found"));
    }

    @Override
    public byte[] generateQRCodeImage(String value) {
        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(
                    value,
                    BarcodeFormat.QR_CODE,
                    QR_CODE_WIDTH,
                    QR_CODE_HEIGHT
            );
            BufferedImage bufferedImage = MatrixToImageWriter.toBufferedImage(bitMatrix);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                ImageIO.write(bufferedImage,"PNG",outputStream);
                return outputStream.toByteArray();

        }catch (IOException | WriterException ex){
            throw new QRCodeGenerationFailedException("QRCode generation failed",ex);
        }
    }

}
