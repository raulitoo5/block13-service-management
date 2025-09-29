package org.example.springcloud13.client.application;

import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.ClientOutputDto;
import org.example.springcloud13.exception.exceptions.EntityNotFound;

import java.util.List;

public interface ClientService {
    ClientOutputDto save(CreateClientDto createClientDto);
    ClientOutputDto getById(Long id)throws EntityNotFound;
    List<ClientOutputDto> getAll() throws EntityNotFound;
    ClientOutputDto update(Long id, UpdateClientDto updateClientDto) throws IllegalArgumentException, EntityNotFound;
    Boolean deleteById(Long id) throws IllegalArgumentException, EntityNotFound;
}
