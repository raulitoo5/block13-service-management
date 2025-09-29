package org.example.springcloud13.trip.application;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.example.springcloud13.client.domain.Client;
import org.example.springcloud13.client.infraestructure.repository.ClientRepository;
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

@Slf4j
@Service
public class TripServiceImpl implements TripService{

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    @Transactional
    public FullTripOutputDto addClientToTrip(Long idTrip, Long idClient) throws IllegalArgumentException, EntityNotFound {
        Validator.validateInt(idClient, Messages.ID_NOT_NULL);
        Validator.validateInt(idTrip, Messages.ID_NOT_NULL);

        Trip trip = tripRepository.findById(idTrip)
                .orElseThrow(() -> new EntityNotFound(Messages.TRIP_NOT_FOUND));

        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new EntityNotFound(Messages.CLIENT_NOT_FOUND));

        trip.getPassengers().add(client);
        tripRepository.save(trip);
        // I don´t know why but I had needed to add the save method of tripRepository
        // because it didn´t update in the dataBase.
        // It is supposed that using @Transactional we didn´t needed to do that
        return globalMapper.tripToFullTripOutputDto(trip);
    }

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
