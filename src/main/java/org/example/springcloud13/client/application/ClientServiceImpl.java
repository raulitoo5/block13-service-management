package org.example.springcloud13.client.application;

import jakarta.transaction.Transactional;
import org.example.springcloud13.client.domain.Client;
import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.ClientOutputDto;
import org.example.springcloud13.client.infraestructure.repository.ClientRepository;
import org.example.springcloud13.exception.exceptions.EntityNotFound;
import org.example.springcloud13.trip.domain.Trip;
import org.example.springcloud13.trip.infraestructure.repository.TripRepository;
import org.example.springcloud13.utils.Messages;
import org.example.springcloud13.utils.mapper.GlobalMapper;
import org.example.springcloud13.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService{

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    @Transactional
    public ClientOutputDto save(CreateClientDto createClientDto) {
        return globalMapper.clientToClientOutputDto(clientRepository.save(globalMapper.createClientDtoToClient(createClientDto)));
    }

    @Override
    public ClientOutputDto getById(Long id) throws EntityNotFound{
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.CLIENT_NOT_FOUND));

        return globalMapper.clientToClientOutputDto(client);
    }

    @Override
    public List<ClientOutputDto> getAll() throws EntityNotFound{
        List<Client> clients = clientRepository.findAll();

        if(clients.isEmpty()){
            throw new EntityNotFound(Messages.ANY_CLIENT_FOUND);
        }

        return clients.stream()
                .map(client -> globalMapper.clientToClientOutputDto(client))
                .toList();
    }

    @Override
    @Transactional
    public ClientOutputDto update(Long id, UpdateClientDto updateClientDto) throws IllegalArgumentException, EntityNotFound {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.CLIENT_NOT_FOUND));

        globalMapper.updateClient(updateClientDto, client);

        return globalMapper.clientToClientOutputDto(clientRepository.save(client));
    }

    @Override
    @Transactional
    public Boolean deleteById(Long id) throws IllegalArgumentException, EntityNotFound {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.CLIENT_NOT_FOUND));

        // I eliminate the associations between the trips and this client because if I don´t do that
        // it will throw an exception from the data base
        List<Trip> trips = tripRepository.findAll();
        if(!trips.isEmpty()){
            for(Trip trip : trips){
                trip.getPassengers().removeIf(client -> client.getId().equals(id));
            }
        }

        clientRepository.deleteById(id);

        return true;
    }
}
