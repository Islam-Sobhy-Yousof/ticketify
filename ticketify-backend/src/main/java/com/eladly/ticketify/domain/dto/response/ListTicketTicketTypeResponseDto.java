package com.eladly.ticketify.domain.dto.response;


import com.eladly.ticketify.domain.enums.TicketStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListTicketTicketTypeResponseDto {
    private UUID id;
    private String name;
    private Double price;


}
