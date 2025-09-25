package org.example.springcloud13.trip.infraestructure.controller.dto.input;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.example.springcloud13.utils.Messages;

import java.util.Date;

@Data
public class CreateTripDto {

    @NotBlank(message = Messages.ORIGIN_NOT_NULL)
    private String origin;

    @NotBlank(message = Messages.DESTINATION_NOT_NULL)
    private String destination;

    @NotNull(message = Messages.DEPARTUREDATE_NOT_NULL)
    @FutureOrPresent(message = Messages.DEPARTUREDATE_NOT_PAST)
    private Date departureDate;

    @NotNull(message = Messages.ARRIVALDATE_NOT_NULL)
    @FutureOrPresent(message = Messages.ARRIVALDATE_NOT_PAST)
    private Date arrivalDate;

    @NotBlank(message = Messages.STATUS_NOT_NULL)
    private String status;
}
