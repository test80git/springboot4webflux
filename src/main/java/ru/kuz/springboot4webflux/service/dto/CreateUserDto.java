package ru.kuz.springboot4webflux.service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
public class CreateUserDto {
    @NotBlank(message = "Имя обязательно для заполнения")
    @Size(min = 2, max = 50, message = "Имя от 2 до 50")
    private String firstName;
    @NotBlank(message = "Фамилия обязательно для заполнения")
    @Size(min = 2, max = 50, message = "Имя от 2 до 50")
    private String lastName;
    @NotBlank(message = "Имя обязательно для заполнения")
    @Email
    private String email;
    @NotBlank(message = "Имя обязательно для заполнения")
    @Size(min = 8, max = 30, message = "Пароль от 8 до 30")
    private String password;
}
