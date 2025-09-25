package org.example.springcloud13.utils.mapper;

import org.example.springcloud13.client.domain.Client;
import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.FullClientOutputDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface GlobalMapper {
    // CLIENT MAPPER
    Client createClientDtoToClient(CreateClientDto createClientDto);
    Client updateClientDtoToClient(UpdateClientDto updateClientDto);
    Client clientSimpleOutputDtoToClient(SimpleClientOutputDto simpleClientOutputDto);
    Client clientFullOutputDtoToClient(FullClientOutputDto fullClientOutputDto);

    CreateClientDto clientToCreateClientDto(Client client);
    UpdateClientDto clientToUpdateClientDto(Client client);
    SimpleClientOutputDto clientToSimpleClientOutputDto(Client client);
    FullClientOutputDto clientToFullClientOutputDto(Client client);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateClientDtoToClient(UpdateClientDto updateClientDto, @MappingTarget Client client);
}
