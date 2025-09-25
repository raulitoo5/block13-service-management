package org.example.springcloud13.client.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.springcloud13.client.application.ClientService;
import org.example.springcloud13.client.infraestructure.controller.dto.input.CreateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.input.UpdateClientDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.FullClientOutputDto;
import org.example.springcloud13.client.infraestructure.controller.dto.output.SimpleClientOutputDto;
import org.example.springcloud13.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.CLIENT_BASE_URL)
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<SimpleClientOutputDto> save(@Valid @RequestBody CreateClientDto createClientDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.save(createClientDto));
    }

    @GetMapping(Constans.CLIENT_GET_TEAM_BY_ID)
    public ResponseEntity<FullClientOutputDto> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(clientService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<SimpleClientOutputDto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(clientService.getAll());
    }

    @PatchMapping(Constans.CLIENT_UPDATE_URL)
    public ResponseEntity<FullClientOutputDto> update(@PathVariable Long id, @Valid @RequestBody UpdateClientDto updateClientDto){
        return ResponseEntity.status(HttpStatus.OK).body(clientService.update(id, updateClientDto));
    }

    @DeleteMapping(Constans.CLIENT_DELETE_BY_ID)
    public ResponseEntity<Boolean> deleteById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(clientService.deleteById(id));
    }
}
