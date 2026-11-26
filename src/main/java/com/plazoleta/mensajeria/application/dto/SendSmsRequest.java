package com.plazoleta.mensajeria.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SendSmsRequest(
        @NotBlank(message = "El celular es obligatorio")
        @Pattern(regexp = "^\\+?\\d{7,15}$", message = "El celular no tiene un formato válido")
        String phone,

        @NotBlank(message = "El mensaje es obligatorio")
        @Size(max = 500, message = "El mensaje no puede superar los 500 caracteres")
        String message) {
}
