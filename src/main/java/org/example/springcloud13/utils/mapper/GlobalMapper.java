package org.example.springcloud13.utils.mapper;

import org.example.springcloud13.client.domain.Client;
import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.FullClientOutputDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;
import org.example.springcloud13.trip.domain.Trip;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.CreateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.input.UpdateTripDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.FullTripOutputDto;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.SimpleTripOutputDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface GlobalMapper {
    // CLIENT MAPPER
    Client createClientDtoToClient(CreateClientDto createClientDto);
    Client updateClient(UpdateClientDto updateClientDto);
    Client clientSimpleOutputDtoToClient(SimpleClientOutputDto simpleClientOutputDto);
    Client clientFullOutputDtoToClient(FullClientOutputDto fullClientOutputDto);

    CreateClientDto clientToCreateClientDto(Client client);
    UpdateClientDto clientToUpdateClientDto(Client client);
    SimpleClientOutputDto clientToSimpleClientOutputDto(Client client);
    FullClientOutputDto clientToFullClientOutputDto(Client client);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateClient(UpdateClientDto updateClientDto, @MappingTarget Client client);

    // TRIP MAPPER
    Trip createTripDtoToTrip(CreateTripDto createTripDto);
    Trip updateTripDtoToTrip(UpdateTripDto updateTripDto);
    Trip tripSimpleOutputDtoToTrip(SimpleClientOutputDto simpleClientOutputDto);
    Trip tripFullOutputDtoToTrip(FullClientOutputDto fullClientOutputDto);

    CreateTripDto tripToCreateTripDto(Trip trip);
    UpdateTripDto tripToUpdateTripDto(Trip trip);
    SimpleTripOutputDto tripToSimpleTriptOutputDto(Trip trip);
    FullTripOutputDto tripToFullTripOutputDto(Trip trip);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTrip(UpdateTripDto updateTripDto, @MappingTarget Trip trip);
}
