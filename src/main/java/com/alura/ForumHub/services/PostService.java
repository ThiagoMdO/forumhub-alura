package com.alura.ForumHub.services;

import com.alura.ForumHub.clients.MediaFeign;
import com.alura.ForumHub.clients.models.Data;
import com.alura.ForumHub.dto.in.PostCreateRequestDTO;
import com.alura.ForumHub.dto.in.PostRequestDTO;
import com.alura.ForumHub.dto.out.PostCreatedResponseDTO;
import com.alura.ForumHub.dto.out.PostResponseDTO;
import com.alura.ForumHub.entities.Post;
import com.alura.ForumHub.entities.UserBlog;
import com.alura.ForumHub.enums.RolesUserEnum;
import com.alura.ForumHub.infra.exceptions.build.ErrorCodeEnum;
import com.alura.ForumHub.infra.exceptions.customExceptions.NotAuthorizedException;
import com.alura.ForumHub.infra.exceptions.customExceptions.PostNotFoundException;
import com.alura.ForumHub.infra.exceptions.customExceptions.UserNotFoundException;
import com.alura.ForumHub.repositories.PostRepository;
import com.alura.ForumHub.repositories.UserRepository;
import com.alura.ForumHub.utils.mapper.ConvertData;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    private final UserRepository userRepository;

    private final ConvertData convertData;

    private final MediaFeign mediaFeign;


    public PostCreatedResponseDTO create(PostCreateRequestDTO postCreatedDTO) {

        var pathImage = mediaFeign.uploadFile(new Data(postCreatedDTO.urlPhoto()));

        return createNewPost(postCreatedDTO, pathImage);
    }

    public Page<PostResponseDTO> getPostsByParams(String title, String category, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        LocalDateTime startDateTime = (startDate != null) ? startDate.atStartOfDay() : null;
        LocalDateTime endDateTime = (endDate != null) ? endDate.atTime(LocalTime.MAX) : null;
        return postRepository.searchPosts(
                title,
                category,
                startDateTime,
                endDateTime,
                pageable
        ).map(PostResponseDTO::new);
    }

    public void delete(String id) {
        var postToDelete = findPostById(id);
        postRepository.delete(postToDelete);
    }

    public String uploadPhoto(String postId, MultipartFile file) {
        Post post = findPostById(postId);


        try {
            // Exemplo simples: salvar localmente
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            String uploadDir = "uploads/posts/";
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Aqui você pode configurar a URL pública dependendo do seu backend ou CDN
            String fileUrl = "/uploads/posts/" + fileName;

            post.setUrlPhoto(fileUrl); // Você precisa ter esse campo na entidade Post
            postRepository.save(post);

            return fileUrl;

        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar imagem", e);
        }
    }

    public PostResponseDTO update(String id, PostRequestDTO postRequestDTO) {
        return updatePostById(id, postRequestDTO);
    }

    private PostResponseDTO updatePostById(String id, PostRequestDTO postRequestDTO) {
        String name = getNameUserAuthenticated();
        var user = getUserInDBByName(name);
        var postInDB = findPostById(id);
        //Verificar se o usuario autenticado é do mesmo id, ou é admim, atualizar o que ta no DB se o campo na request for diferente de null
        checkIfAuthorized(user, postInDB.getCreatedByUser().getId().toString());
        postInDB.updateEntity(postRequestDTO, user);

        var postSaved = saveAndGetPostCreated(postInDB);

        return new PostResponseDTO(postSaved);
    }

    private void checkIfAuthorized(UserBlog userAuthenticated, String idUserRequest) {
        boolean isOwner = userAuthenticated.getId().toString().equals(idUserRequest);
        boolean isAdmin = userAuthenticated.getRoles().stream()
                .anyMatch(role -> role.getTypeRole().equals(RolesUserEnum.ADMIN));

        if (!isOwner && !isAdmin) throw new NotAuthorizedException(ErrorCodeEnum.THE_USER_CANNOT_BE_CHANGED, HttpStatus.BAD_REQUEST);
    }

    private Post findPostById(String id) {
        return postRepository.findById(UUID.fromString(id)).orElseThrow(() -> new PostNotFoundException(ErrorCodeEnum.POST_NOT_FOUND, HttpStatus.NOT_FOUND));
    }

    private PostCreatedResponseDTO createNewPost(PostCreateRequestDTO postCreatedDTO, String pathFile) {

        String name = getNameUserAuthenticated();

        var user = getUserInDBByName(name);

        var newPost = buildNewPost(postCreatedDTO, user, pathFile);

        var postCreated = saveAndGetPostCreated(newPost);

        return new PostCreatedResponseDTO(postCreated);
    }

    private Post saveAndGetPostCreated(Post newPost){return postRepository.save(newPost);}

    private Post buildNewPost(PostCreateRequestDTO postCreatedDTO, UserBlog user, String pathFile) {
        var newPost = convertData.getDataByJson(
                convertData.transformInJson(postCreatedDTO),
                Post.class
        );

        newPost.setCreatedByUser(user);
        newPost.setUrlPhoto(pathFile);

        return newPost;
    }

    private String getNameUserAuthenticated() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    private UserBlog getUserInDBByName(String name) {
        return userRepository.findByName(name).orElseThrow(() -> new UserNotFoundException(ErrorCodeEnum.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
    }

    public Page<PostResponseDTO> getAllPosts(Pageable pageable) {
        return postRepository.findByStatusIgnoreCase("publicado", pageable)
                .map(PostResponseDTO::new);
    }
}
