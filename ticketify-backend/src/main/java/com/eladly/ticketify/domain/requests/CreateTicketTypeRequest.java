package com.eladly.ticketify.domain.requests;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateTicketTypeRequest {
    private String name;
    private String description;
    private Integer totalAvailable;
    private Double price;

}
