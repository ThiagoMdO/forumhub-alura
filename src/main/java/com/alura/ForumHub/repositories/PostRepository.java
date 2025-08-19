package com.alura.ForumHub.repositories;

import com.alura.ForumHub.entities.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {

    @Query(
        "SELECT p " +
        "FROM Post p " +
        "WHERE (:title IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :title, '%'))) " +
            "AND (p.status = 'publicado') " +
            "AND (:category IS NULL OR LOWER(p.category) LIKE LOWER(CONCAT('%', :category, '%'))) " +
            "AND (:startDate IS NULL OR p.dataCreated >= :startDate) " +
            "AND (:endDate IS NULL OR p.dataCreated <= :endDate)"
    )
    Page<Post> searchPosts(
        @Param("title") String title,
        @Param("category") String category,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate,
        Pageable pageable
    );

    Page<Post> findByStatusIgnoreCase(String status, Pageable pageable);
}
