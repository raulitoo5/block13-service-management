package org.example.springcloud13.client.infraestructure.controller.dto.input;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UpdateClientDto {
    @NotNull
    private Long id;

    private String name;
    private String lastName;

    @Positive
    private int age;

    @Email
    private String email;

    private String phone;
}
