package com.alura.ForumHub.dto.in;

import jakarta.validation.constraints.NotBlank;

public record UserRequestLoginDTO(
        @NotBlank(message = "Por favor insira o nome.")
        String name,

        @NotBlank(message = "Por favor insina a senha.")
        String password
) {
}
