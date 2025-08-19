package com.alura.ForumHub.repositories;

import com.alura.ForumHub.entities.UserBlog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.UUID;

public interface UserRepositorySecurity extends JpaRepository<UserBlog, UUID> {

    UserDetails findByName(String name);
}
