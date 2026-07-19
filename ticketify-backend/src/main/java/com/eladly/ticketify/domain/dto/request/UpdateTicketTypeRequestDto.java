package com.eladly.ticketify.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class UpdateTicketTypeRequestDto {

    private UUID id;
    @NotBlank(message = "type name can't be blank")
    @Size(min = 2, max = 100, message = "type name must be between 2 and 100 characters")
    private String name;

    @NotNull(message = "price is required")
    @PositiveOrZero(message = "price must be zero or greater")
    private Double price;

    private String description;
    private Integer totalAvailable;

}
