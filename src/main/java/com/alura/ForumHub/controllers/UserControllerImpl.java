package com.alura.ForumHub.controllers;

import com.alura.ForumHub.dto.in.UserRequestLoginDTO;
import com.alura.ForumHub.dto.out.UserResponseDTO;
import com.alura.ForumHub.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/auth")
@RequiredArgsConstructor
public class UserControllerImpl {

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> loginUser(@Valid @RequestBody UserRequestLoginDTO loginDTO) {
        UserResponseDTO responseDTO = userService.login(loginDTO);

        return ResponseEntity.ok(responseDTO);
    }

}
