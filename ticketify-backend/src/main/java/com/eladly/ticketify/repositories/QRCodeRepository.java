package com.eladly.ticketify.repositories;

import com.eladly.ticketify.domain.entities.QRCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface QRCodeRepository extends JpaRepository<QRCode, UUID> {
    @Query(
            "select qr from QRCode qr " +
                    "left join fetch qr.ticket t " +
                    "left join fetch t.purchaser " +
                    "where t.id = :ticketId and t.purchaser.id = :purchaserId"
    )
    Optional<QRCode> getQRCodeByTicketIdAndPurchaserId(
            @Param("ticketId") UUID ticketId,
            @Param("purchaserId") UUID purchaserId
    );
}
