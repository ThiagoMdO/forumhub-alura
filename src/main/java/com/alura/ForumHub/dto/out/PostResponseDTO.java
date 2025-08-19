package com.alura.ForumHub.dto.out;


import com.alura.ForumHub.entities.Post;

public record PostResponseDTO(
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
    String videoLink,
    String lastDateUpdated,
    String updatedByUser,
    String nameUserUpdate
) {
    public PostResponseDTO(Post post) {
        this(
            post.getId().toString(),
            post.getStatus(),
            post.getTitle(),
            post.getText(),
            post.getUrlPhoto(),
            post.getCategory(),
            post.getTimeToRead(),
            post.getDataCreated().toString(),
            post.getCreatedByUser() != null ? post.getCreatedByUser().getId().toString() : null,
            post.getCreatedByUser() != null ? post.getCreatedByUser().getName() : null,
            post.getVideoLink(),
            post.getLastDateUpdated() != null ? post.getLastDateUpdated().toString() : null,
            post.getUpdatedByUser() != null ? post.getUpdatedByUser().toString() : null,
            post.getNameUserUpdate()
        );
    }
}
