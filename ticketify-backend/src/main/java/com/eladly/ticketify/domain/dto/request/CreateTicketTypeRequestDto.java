package com.eladly.ticketify.domain.dto.request;

import jakarta.validation.constraints.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateTicketTypeRequestDto {

    @NotBlank(message = "type name can't be blank")
    @Size(min = 2, max = 100, message = "type name must be between 2 and 100 characters")
    private String name;

    @NotNull(message = "price is required")
    @PositiveOrZero(message = "price must be zero or greater")
    private Double price;

    private String description;
    private Integer totalAvailable;

}
