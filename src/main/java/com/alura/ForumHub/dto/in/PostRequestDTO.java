package com.alura.ForumHub.dto.in;

public record PostRequestDTO(
        String id,

        String status,

        String title,

        String text,

        String urlPhoto,

        String category,

        String timeToRead,

        String videoLink
) {
}
