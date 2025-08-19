package com.alura.ForumHub.repositories;

import com.alura.ForumHub.entities.UserBlog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserBlog, UUID> {
    Optional<UserBlog> findByName(String name);
}
