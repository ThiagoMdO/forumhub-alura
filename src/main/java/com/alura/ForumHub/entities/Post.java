package com.alura.ForumHub.entities;

import com.alura.ForumHub.dto.in.PostRequestDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@ToString(exclude = "createdByUser")
@EqualsAndHashCode(of = "id")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "O status não pode ser nulo")
    private String status;

    @NotBlank(message = "O título não pode ser nulo")
    private String title;

    @NotBlank(message = "O texto não pode ser nulo")
    private String text;

    private String urlPhoto;

    @NotBlank(message = "A categoria não pode ser nulo")
    private String category;

    private String timeToRead;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime dataCreated;

    @ManyToOne(fetch = FetchType.LAZY)//verificar depois
    @JoinColumn(name = "user_id")
    private UserBlog createdByUser;

    private String videoLink;

    private LocalDateTime lastDateUpdated;
    private UUID updatedByUser;
    private String nameUserUpdate;


    public void updateEntity(PostRequestDTO requestDTO, UserBlog user) {
        status = requestDTO.status() != null ? requestDTO.status() : status;
        title = requestDTO.title() != null ? requestDTO.title() : title;
        text = requestDTO.text() != null ? requestDTO.text() : text;
        urlPhoto = requestDTO.urlPhoto() != null ? requestDTO.urlPhoto() : urlPhoto;
        category = requestDTO.category() != null ? requestDTO.category() : category;
        timeToRead = requestDTO.timeToRead() != null ? requestDTO.timeToRead() : timeToRead;
        videoLink = requestDTO.videoLink() != null ? requestDTO.videoLink() : videoLink;
        lastDateUpdated = LocalDateTime.now();
        updatedByUser = user.getId();
        nameUserUpdate = user.getName();
    }

}

