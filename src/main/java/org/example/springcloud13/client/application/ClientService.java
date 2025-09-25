package org.example.springcloud13.client.application;

import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.FullClientOutputDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;

import java.util.List;

public interface ClientService {
    SimpleClientOutputDto save(CreateClientDto createClientDto);
    FullClientOutputDto getById(Long id);
    List<SimpleClientOutputDto> getAll();
    FullClientOutputDto update(Long id, UpdateClientDto updateClientDto);
    Boolean deleteById(Long id);
}
