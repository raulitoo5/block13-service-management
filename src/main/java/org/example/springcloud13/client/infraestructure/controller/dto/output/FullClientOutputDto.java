package org.example.springcloud13.client.infraestructure.controller.dto.output;

import lombok.Data;
import org.example.springcloud13.trip.infraestructure.controller.dto.ouput.SimpleTripOutputDto;

@Data
public class FullClientOutputDto {
    private Long id;

    private String name;
    private String lastName;
    private int age;
    private String email;
    private String phone;
    private SimpleTripOutputDto trip;
}
