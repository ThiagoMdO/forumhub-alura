package com.alura.ForumHub.controllers;

import com.alura.ForumHub.dto.in.PostCreateRequestDTO;
import com.alura.ForumHub.dto.in.PostRequestDTO;
import com.alura.ForumHub.dto.out.PostCreatedResponseDTO;
import com.alura.ForumHub.dto.out.PostResponseDTO;
import com.alura.ForumHub.services.PostService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@RestController
@RequestMapping("/v1/api/blog")
@RequiredArgsConstructor
public class BlogController {

    private final PostService postService;

    @PostMapping("/auth/create/post")
    @Secured("ROLE_EDITOR")
    public ResponseEntity<PostCreatedResponseDTO> createPost(
        @RequestBody @Valid PostCreateRequestDTO postCreatedDTO) {
            PostCreatedResponseDTO responseCreatedDTO = postService.create(postCreatedDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(responseCreatedDTO);
    }
    @PutMapping("/auth/update/post/{id}")
    public ResponseEntity<PostResponseDTO> updatePost(@PathVariable String id, @Valid @RequestBody PostRequestDTO postUpdateDTO) {
        PostResponseDTO responseDTO = postService.update(id, postUpdateDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/auth/delete/post/{id}")
    @Transactional
    @Secured("ROLE_ADMIN")
    public ResponseEntity<Void> deletePost(@PathVariable String id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PostResponseDTO>> getPostsByParams(
        @RequestParam(required = false) String title,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) @DateTimeFormat (iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat (iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        @PageableDefault(size = 10, page = 0, sort = {"title"}) Pageable pageable
    ) {
        Page<PostResponseDTO> posts = postService.getPostsByParams(title, category, startDate, endDate, pageable);

        return ResponseEntity.ok(posts);
    }

    @GetMapping
    public ResponseEntity<Page<PostResponseDTO>> getAllPosts(@PageableDefault(size = 10, page = 0, sort = {"title"}) Pageable pageable) {
        return ResponseEntity.ok(postService.getAllPosts(pageable));
    }

    @PostMapping("/auth/upload/photo/{postId}")
    public ResponseEntity<String> uploadPostPhoto(@PathVariable String postId,@RequestParam("file") MultipartFile file) {

        String imageUrl = postService.uploadPhoto(postId, file);

        return ResponseEntity.ok(imageUrl);
    }

}
