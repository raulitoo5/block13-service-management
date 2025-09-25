package org.example.springcloud13.trip.infraestructure.controller.dto.input;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import org.example.springcloud13.utils.Messages;

import java.util.Date;

public class UpdateTripDto {

    @NotNull(message = Messages.ID_NOT_NULL)
    private Long id;

    private String origin;
    private String destination;

    @FutureOrPresent
    private Date departureDate;

    @FutureOrPresent
    private Date arrivalDate;

    private String status;
}
