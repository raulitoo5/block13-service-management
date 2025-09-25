package org.example.springcloud13.client.infraestructure.controller.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.springcloud13.utils.Messages;

@Data
public class CreateClientDto {
    @NotBlank(message = Messages.NAME_NOT_NULL)
    private String name;

    @NotBlank(message = Messages.LASTNAME_NOT_NULL)
    private String lastName;

    @NotNull(message = Messages.AGE_NOT_NULL)
    @Positive(message = Messages.AGE_NOT_NEGATIVE)
    private int age;

    @NotBlank(message = Messages.EMAIL_NOT_NULL)
    @Email(message = Messages.INCORRECT_EMAIL_FORMAT)
    private String email;

    @NotNull(message = Messages.PHONE_NOT_NULL)
    private String phone;
}
