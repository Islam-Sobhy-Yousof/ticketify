package com.eladly.ticketify.domain.dto.response;


import com.eladly.ticketify.domain.enums.EventStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateEventResponseDto {
    private UUID id;
    private String name;
    private LocalDateTime start;
    private LocalDateTime end;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private String venue;
    private EventStatusEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    List<UpdateTicketTypeResponseDto> ticketType;


    //TODO : when you delete a ticket type when updating the whole event is deted fix this
}
