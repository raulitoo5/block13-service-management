package org.example.springcloud13.trip.infraestructure.controller.dto.ouput;

import lombok.Data;

import java.util.Date;

@Data
public class SimpleTripOutputDto {
    private String origin;
    private String destination;
    private Date departureDate;
    private Date arrivalDate;
    private String status;
}
