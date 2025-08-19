package com.alura.ForumHub.dto.out;


import com.alura.ForumHub.entities.Post;

public record PostCreatedResponseDTO(
    String id,
    String status,
    String title,
    String text,
    String urlPhoto,
    String category,
    String timeToRead,
    String dataCreated,
    String createdByUser,
    String nameUser,
    String videoLink
) {
    public PostCreatedResponseDTO(Post post) {
        this(
            post.getId().toString(),
            post.getStatus(),
            post.getTitle(),
            post.getText(),
            post.getUrlPhoto() != null ? post.getUrlPhoto() : null,
            post.getCategory(),
            post.getTimeToRead(),
            post.getDataCreated().toString(),
            post.getCreatedByUser() != null ? post.getCreatedByUser().getId().toString() : null,
            post.getCreatedByUser() != null ? post.getCreatedByUser().getName() : null,
            post.getVideoLink()
        );
    }
}
