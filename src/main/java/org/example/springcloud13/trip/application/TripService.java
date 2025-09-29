package org.example.springcloud13.trip.application;

import org.example.springcloud13.exception.exceptions.EntityNotFound;
import org.example.springcloud13.exception.exceptions.TripCapacityExceededException;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.CreateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.UpdateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.FullTripOutputDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.SimpleTripOutputDto;

import java.util.List;

public interface TripService {
    SimpleTripOutputDto save(CreateTripDto createTripDto);
    FullTripOutputDto getById(Long id) throws EntityNotFound;
    List<SimpleTripOutputDto> getAll() throws EntityNotFound;
    FullTripOutputDto update(Long id, UpdateTripDto updateTripDto) throws IllegalArgumentException, EntityNotFound;
    Boolean deleteById(Long id) throws IllegalArgumentException, EntityNotFound;

    FullTripOutputDto addClientToTrip(Long idTrip, Long idClient) throws IllegalArgumentException, EntityNotFound, TripCapacityExceededException;
    Integer countPassengers(Long idTrip) throws IllegalArgumentException, EntityNotFound;
    FullTripOutputDto updateStatus(Long idTrip, String newStatus) throws IllegalArgumentException, EntityNotFound;
}
