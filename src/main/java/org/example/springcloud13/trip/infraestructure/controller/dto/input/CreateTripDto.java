package org.example.springcloud13.trip.infraestructure.controller.dto.input;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class CreateTripDto {

    @NotBlank
    private String origin;

    @NotBlank
    private String destination;

    @NotNull
    @FutureOrPresent
    private Date departureDate;

    @NotNull
    @FutureOrPresent
    private Date arrivalDate;

    @NotBlank
    private String status;
}
