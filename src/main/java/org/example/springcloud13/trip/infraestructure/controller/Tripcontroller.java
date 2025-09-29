package org.example.springcloud13.trip.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.springcloud13.trip.application.TripService;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.CreateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.UpdateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.FullTripOutputDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.SimpleTripOutputDto;
import org.example.springcloud13.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.TRIP_BASE_URL)
public class Tripcontroller {

    @Autowired
    private TripService tripService;


    @PostMapping
    public ResponseEntity<SimpleTripOutputDto> save(@Valid @RequestBody CreateTripDto createTripDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(tripService.save(createTripDto));
    }

    // The URL must be: localhost//8080: trips/addClient/idTrip?idClient=3
    @PostMapping(Constans.ADD_CLIENT_TO_TRIP)
    public ResponseEntity<FullTripOutputDto> addClientToTrip(@PathVariable Long idTrip, @RequestParam Long idClient){
        return ResponseEntity.status(HttpStatus.CREATED).body(tripService.addClientToTrip(idTrip, idClient));
    }

    @GetMapping(Constans.TRIP_GET_BY_ID)
    public ResponseEntity<FullTripOutputDto> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<SimpleTripOutputDto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.getAll());
    }

    @PatchMapping(Constans.TRIP_UPDATE_URL)
    public ResponseEntity<FullTripOutputDto> update(@PathVariable Long id, @Valid @RequestBody UpdateTripDto updateTripDto){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.update(id, updateTripDto));
    }

    @DeleteMapping(Constans.TRIP_DELETE_BY_ID)
    public ResponseEntity<Boolean> deleteById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.deleteById(id));
    }

    @GetMapping(Constans.TRIP_COUNT_PASSENGERS)
    public ResponseEntity<Integer> countPassengers(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.countPassengers(id));
    }

    @PatchMapping(Constans.UPDATE_TRIP_STATUS)
    public ResponseEntity<FullTripOutputDto> updateTrip(@PathVariable Long id, @PathVariable String newStatus){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.updateStatus(id, newStatus));
    }

    @GetMapping(Constans.TRIP_AVAILABILITY)
    public ResponseEntity<Boolean> isTripFull(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(tripService.countPassengers(id) <= Constans.MAX_TRIP_PASSENGERS);
    }
}
