package com.eladly.ticketify.domain.dto.response;


import com.eladly.ticketify.domain.enums.TicketStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetTicketResponseDto {
    private UUID id;
    private TicketStatusEnum status;
    private Double price;
    private String description;
    private String eventVenue;
    private String eventName;
    private LocalDateTime eventStart;
    private LocalDateTime eventEnd;
}
