package com.alura.ForumHub.dto.out;

public record UserResponseDTO (
        String Token
){

    public static UserResponseDTO createDTO(String token) {
        return new UserResponseDTO(token);
    }
}
