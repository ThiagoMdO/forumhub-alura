package com.alura.ForumHub.infra.exceptions;

import com.alura.ForumHub.infra.exceptions.build.ErrorCodeEnum;
import com.alura.ForumHub.infra.exceptions.build.Problem;
import com.alura.ForumHub.infra.exceptions.customExceptions.UserNotFoundException;
import feign.FeignException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Object> handlerUserNotFoundException() {
        StandardCustomException userNotFoundException = new UserNotFoundException(ErrorCodeEnum.USER_NOT_FOUND, HttpStatus.NOT_FOUND);
        var problem = new Problem(userNotFoundException.getMessageErrorCode(), userNotFoundException.getHttpStatus());
        return ResponseEntity.status(userNotFoundException.getHttpStatus()).body(problem);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Object> handlerBadCredentialsException() {
        StandardCustomException badCredentialsException = new UserNotFoundException(ErrorCodeEnum.USER_NOT_FOUND, HttpStatus.NOT_FOUND);
        var problem = new Problem(badCredentialsException.getMessageErrorCode(), badCredentialsException.getHttpStatus());
        return ResponseEntity.status(badCredentialsException.getHttpStatus()).body(problem);
    }

    @ExceptionHandler(FeignException.class)
    public final ResponseEntity<Object> handlerFeignException(FeignException e){
        var problem = new Problem(ErrorCodeEnum.BAD_REQUEST_FEIGN.getMessage(), HttpStatus.UNPROCESSABLE_ENTITY);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(problem);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        var errorResponse = new Problem(ex.getMessage(), HttpStatus.BAD_REQUEST);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> handlerConstraintViolationException(ConstraintViolationException ex) {
        var problem = new Problem(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handlerMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        var problem = new Problem(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problem);
    }

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Object> handlerAllExceptions(Exception ex){
        var problem = new Problem(ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problem);
    }
}
