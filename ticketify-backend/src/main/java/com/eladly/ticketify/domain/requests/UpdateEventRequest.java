package com.eladly.ticketify.domain.requests;

import com.eladly.ticketify.domain.enums.EventStatusEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class UpdateEventRequest {

    @NotBlank(message = "event name can't be blank")
    @Size(min = 3, max = 150, message = "event name must be between 3 and 150 characters")
    private String name;

    private LocalDateTime start;

    private LocalDateTime end;

    private LocalDateTime salesStart;

    private LocalDateTime salesEnd;

    @NotBlank(message = "venue can't be blank")
    @Size(min = 3, max = 200, message = "venue must be between 3 and 200 characters")
    private String venue;

    @NotNull(message = "status is required")
    private EventStatusEnum status;

    @NotEmpty(message = "at least one ticket type is required")
    private List<@Valid UpdateTicketTypeRequest> ticketTypes = new ArrayList<>();
}
