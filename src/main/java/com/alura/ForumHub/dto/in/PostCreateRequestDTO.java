package com.alura.ForumHub.dto.in;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PostCreateRequestDTO(
    @NotNull(message = "O status não pode ser nulo")
    String status,

    @NotBlank(message = "O título não pode ser nulo")
    String title,

    @NotBlank(message = "O texto não pode ser nulo")
    String text,

    @NotBlank(message = "A categoria não pode ser nulo")
    String category,

    String urlPhoto,

    String timeToRead,

    String videoLink
) {
}
