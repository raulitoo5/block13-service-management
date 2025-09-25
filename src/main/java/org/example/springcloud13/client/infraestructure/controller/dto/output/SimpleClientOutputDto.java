package org.example.springcloud13.client.infraestructure.controller.dto.output;

import lombok.Data;

@Data
public class SimpleClientOutputDto {
    private Long id;

    private String name;
    private String lastName;
    private int age;
    private String email;
    private String phone;
}
