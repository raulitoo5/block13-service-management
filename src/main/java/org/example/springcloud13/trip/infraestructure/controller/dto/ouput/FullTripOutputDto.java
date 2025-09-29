package org.example.springcloud13.trip.infraestructure.controller.dto.ouput;

import lombok.Data;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;

import java.util.Date;
import java.util.List;

@Data
public class FullTripOutputDto {
    private String origin;
    private String destination;
    private Date departureDate;
    private Date arrivalDate;
    private String status;
    private List<SimpleClientOutputDto> passengers;
}
