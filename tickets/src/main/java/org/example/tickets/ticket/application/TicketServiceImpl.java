package org.example.tickets.ticket.application;

import lombok.extern.slf4j.Slf4j;
import org.example.tickets.ticket.infraestructure.controller.dto.input.CreateTicketDto;
import org.example.tickets.ticket.infraestructure.repository.TicketsRepository;
import org.example.tickets.utils.dtos.ClientOutputDto;
import org.example.tickets.utils.dtos.TripOutputDto;
import org.example.tickets.utils.mapper.GlobalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private GlobalMapper globalMapper;
    @Autowired
    private ServiceManagement serviceManagement;
    @Autowired
    private TicketsRepository ticketsRepository;


    @Override
    @Transactional
    public CreateTicketDto save(Long idTrip, Long idClient) {
        ClientOutputDto clientOutputDto = serviceManagement.getClientById(idClient);
        TripOutputDto tripOutputDto = serviceManagement.getTripById(idTrip);

        log.info("Client " + clientOutputDto);
        log.info("Trip " + tripOutputDto);

        serviceManagement.addClient(idTrip, idClient);

        CreateTicketDto ticket = CreateTicketDto.builder()
                .passengerId(idClient)
                .passengerName(clientOutputDto.getName())
                .passengerEmail(clientOutputDto.getEmail())
                .tripOrigin(tripOutputDto.getOrigin())
                .tripDestination(tripOutputDto.getDestination())
                .departureDate(tripOutputDto.getDepartureDate())
                .arrivalDate(tripOutputDto.getArrivalDate())
                .build();

        ticketsRepository.save(globalMapper.CreateTicketDtoToTicket(ticket));

        return ticket;
    }
}
