package com.alura.ForumHub.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RolesUserEnum {
    ADMIN ("admin"),
    EDITOR ("editor"),
    COMMON_USER("common_user");

    final String message;
}
