package com.alura.ForumHub.services;


import com.alura.ForumHub.dto.in.UserRequestLoginDTO;
import com.alura.ForumHub.dto.out.UserResponseDTO;
import com.alura.ForumHub.entities.UserBlog;
import com.alura.ForumHub.repositories.UserRepository;
import com.alura.ForumHub.repositories.UserRepositorySecurity;
import com.alura.ForumHub.infra.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    private static final org.slf4j.Logger logger = LoggerFactory.getLogger(UserService.class);

    public UserResponseDTO login(UserRequestLoginDTO loginDTO) {
        return getUserByName(loginDTO);
    }

    private UserResponseDTO getUserByName(UserRequestLoginDTO userRequest) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(userRequest.name(), userRequest.password());
        var auth = authenticationManager.authenticate(usernamePassword);
        logger.info(auth.getPrincipal().toString());
        var token = tokenService.generateToken((UserBlog) auth.getPrincipal());

        return UserResponseDTO.createDTO(token);
    }


}
