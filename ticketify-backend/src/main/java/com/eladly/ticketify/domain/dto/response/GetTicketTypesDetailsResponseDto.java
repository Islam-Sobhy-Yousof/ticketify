package com.eladly.ticketify.domain.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetTicketTypesDetailsResponseDto {
    private UUID id;
    private String name;
    private String description;
    private Integer totalAvailable;
    private Double price;

}
