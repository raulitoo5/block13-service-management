package org.example.springcloud13.client.application;

import jakarta.transaction.Transactional;
import org.example.springcloud13.client.domain.Client;
import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.FullClientOutputDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;
import org.example.springcloud13.client.infraestructure.repository.ClientRepository;
import org.example.springcloud13.exception.exceptions.EntityNotFound;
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
    private GlobalMapper globalMapper;

    @Override
    @Transactional
    public SimpleClientOutputDto save(CreateClientDto createClientDto) {
        return globalMapper.clientToSimpleClientOutputDto(clientRepository.save(globalMapper.createClientDtoToClient(createClientDto)));
    }

    @Override
    public FullClientOutputDto getById(Long id) {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.CLIENT_NOT_FOUND));

        return globalMapper.clientToFullClientOutputDto(client);
    }

    @Override
    public List<SimpleClientOutputDto> getAll() {
        List<Client> clients = clientRepository.findAll();

        if(clients.isEmpty()){
            throw new EntityNotFound(Messages.ANY_CLIENT_FOUND);
        }

        return clients.stream()
                .map(client -> globalMapper.clientToSimpleClientOutputDto(client))
                .toList();
    }

    @Override
    @Transactional
    public FullClientOutputDto update(Long id, UpdateClientDto updateClientDto) {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.CLIENT_NOT_FOUND));

        globalMapper.updateClientDtoToClient(updateClientDto, client);

        return globalMapper.clientToFullClientOutputDto(clientRepository.save(client));


    }

    @Override
    public Boolean deleteById(Long id) {
        Validator.validateInt(id, Messages.ID_NOT_NULL);

        try{
            clientRepository.deleteById(id);
        }catch (EntityNotFound e){
            throw new EntityNotFound(Messages.CLIENT_NOT_FOUND);
        }

        return true;
    }
}
