package com.alura.ForumHub.infra.exceptions.customExceptions;

import com.alura.ForumHub.infra.exceptions.StandardCustomException;
import com.alura.ForumHub.infra.exceptions.build.ErrorCodeEnum;
import org.springframework.http.HttpStatus;

public class NotAuthorizedException extends StandardCustomException {
    public NotAuthorizedException(ErrorCodeEnum codeEnum, HttpStatus httpStatus) {
        super(codeEnum, httpStatus);
    }
}
