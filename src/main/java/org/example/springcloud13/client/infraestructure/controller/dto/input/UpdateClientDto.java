package org.example.springcloud13.client.infraestructure.controller.dto.input;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.springcloud13.utils.Messages;

@Data
public class UpdateClientDto {
    @NotNull(message = Messages.ID_NOT_NULL)
    private Long id;

    private String name;
    private String lastName;

    @Positive(message = Messages.AGE_NOT_NEGATIVE)
    private int age;

    @Email(message = Messages.INCORRECT_EMAIL_FORMAT)
    private String email;

    private String phone;
}
