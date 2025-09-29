package org.example.springcloud13.trip.application;

import org.example.springcloud13.client.infraestructure.controller.dto.output.FullClientOutputDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;
import org.example.springcloud13.exception.exceptions.EntityNotFound;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.CreateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.UpdateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.FullTripOutputDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.SimpleTripOutputDto;

import java.util.List;

public interface TripService {
    FullTripOutputDto addClientToTrip(Long idTrip, Long idClient) throws IllegalArgumentException, EntityNotFound;
    SimpleTripOutputDto save(CreateTripDto createTripDto);
    FullTripOutputDto getById(Long id);
    List<SimpleTripOutputDto> getAll();
    FullTripOutputDto update(Long id, UpdateTripDto updateTripDto);
    Boolean deleteById(Long id);
}
