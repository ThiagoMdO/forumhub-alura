package com.alura.ForumHub.infra.exceptions.build;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCodeEnum {
    NOT_FOUND("Não encontrado."),

    USER_NOT_FOUND("Usuario não encontrado."),

    POST_NOT_FOUND("Post não encontrado"),

    BAD_REQUEST("Erro no preenchimento do formulário."),

    BAD_REQUEST_FEIGN("Falha ao carregar o aquivo de foto do post"),

    THE_USER_CANNOT_BE_CHANGED("Não tem permissão para alterar esse item, apenas o autor ou ADM podem alterar."),

    NOT_ALL0WED_CHANGE_PASSWORD_FROM_OTHER_USER("Não permitido alterar senha de outro usuário"),

    SYSTEM_ERROR("Erro no servidor"),

    TOKEN_EXPIRED("O token está expirado, logue novamente");

    private final String message;
}

