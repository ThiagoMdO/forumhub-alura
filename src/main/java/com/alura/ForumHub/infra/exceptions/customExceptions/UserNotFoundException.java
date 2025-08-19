package com.alura.ForumHub.infra.exceptions.customExceptions;

import com.alura.ForumHub.infra.exceptions.StandardCustomException;
import com.alura.ForumHub.infra.exceptions.build.ErrorCodeEnum;
import org.springframework.http.HttpStatus;

public class UserNotFoundException extends StandardCustomException {
    public UserNotFoundException(ErrorCodeEnum codeEnum, HttpStatus httpStatus) {
        super(codeEnum, httpStatus);
    }
}
