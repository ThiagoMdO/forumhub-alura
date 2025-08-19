package com.alura.ForumHub.services;

import com.alura.ForumHub.infra.exceptions.build.ErrorCodeEnum;
import com.alura.ForumHub.infra.exceptions.customExceptions.UserNotFoundException;
import com.alura.ForumHub.repositories.UserRepositorySecurity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepositorySecurity userRepositorySecurity;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = userRepositorySecurity.findByName(username);

        if (user == null) throw new UserNotFoundException(ErrorCodeEnum.USER_NOT_FOUND, HttpStatus.NOT_FOUND);

        return user;
    }
}
