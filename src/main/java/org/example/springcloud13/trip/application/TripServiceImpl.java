package org.example.springcloud13.trip.application;

import org.example.springcloud13.exception.exceptions.EntityNotFound;
import org.example.springcloud13.trip.domain.Trip;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.CreateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.UpdateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.FullTripOutputDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.SimpleTripOutputDto;
import org.example.springcloud13.trip.infraestructure.repository.TripRepository;
import org.example.springcloud13.utils.Messages;
import org.example.springcloud13.utils.mapper.GlobalMapper;
import org.example.springcloud13.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripServiceImpl implements TripService{

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    public SimpleTripOutputDto save(CreateTripDto createTripDto) {
        return globalMapper.tripToSimpleTriptOutputDto(tripRepository.save(globalMapper.createTripDtoToTrip(createTripDto)));
    }

    @Override
    public FullTripOutputDto getById(Long id) {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.TRIP_NOT_FOUND));

        return globalMapper.tripToFullTripOutputDto(trip);
    }

    @Override
    public List<SimpleTripOutputDto> getAll() {
        List<Trip> trips = tripRepository.findAll();

        if(trips.isEmpty()){
            throw new EntityNotFound(Messages.ANY_TRIP_FOUND);
        }

        return trips.stream()
                .map(trip -> globalMapper.tripToSimpleTriptOutputDto(trip))
                .toList();

    }

    @Override
    public FullTripOutputDto update(Long id, UpdateTripDto updateTripDto) {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.TRIP_NOT_FOUND));

        globalMapper.updateTrip(updateTripDto, trip);

        return globalMapper.tripToFullTripOutputDto(tripRepository.save(trip));
    }

    @Override
    public Boolean deleteById(Long id) {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        try{
            tripRepository.deleteById(id);
        }catch (EntityNotFound e){
            throw new EntityNotFound(Messages.TRIP_NOT_FOUND);
        }

        return true;
    }
}
