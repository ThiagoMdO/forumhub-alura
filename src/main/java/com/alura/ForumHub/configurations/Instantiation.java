package com.alura.ForumHub.configurations;


import com.alura.ForumHub.entities.Role;
import com.alura.ForumHub.entities.UserBlog;
import com.alura.ForumHub.enums.RolesUserEnum;
import com.alura.ForumHub.repositories.RoleRepository;
import com.alura.ForumHub.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class Instantiation implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {

        if (roleRepository.count() == 0) {
            Role adm = Role.builder()
            .typeRole(RolesUserEnum.ADMIN)
            .build();
            Role editor = Role.builder()
            .typeRole(RolesUserEnum.EDITOR)
            .build();
            Role common = Role.builder()
            .typeRole(RolesUserEnum.COMMON_USER)
            .build();

            roleRepository.saveAll(Arrays.asList(adm, editor, common));
        }

        userRepository.deleteAll();


        Role admRole = roleRepository.findByTypeRole(RolesUserEnum.ADMIN)
        .orElseThrow(() -> new RuntimeException("Role ADM_USER not found"));
        Role editorRole = roleRepository.findByTypeRole(RolesUserEnum.EDITOR)
        .orElseThrow(() -> new RuntimeException("Role EDITOR not found"));
        Role commonRole = roleRepository.findByTypeRole(RolesUserEnum.COMMON_USER)
        .orElseThrow(() -> new RuntimeException("Role COMMON_USER not found"));

        List<Role> roleAdm = Arrays.asList(admRole, editorRole, commonRole);
        List<Role> roleEditor = Arrays.asList(editorRole, commonRole);

        var encrypt = new BCryptPasswordEncoder();

        var passwordUser1 = encrypt.encode("12345678");
        var passwordUser2 = encrypt.encode("123456789");

        UserBlog user1 = UserBlog.builder()
            .name("Alura1")
            .password(passwordUser1)
            .roles(roleAdm)
            .build();

        UserBlog user2 = UserBlog.builder()
            .name("Alura2")
            .password(passwordUser2)
            .roles(roleEditor)
            .build();

        userRepository.save(user1);
        userRepository.save(user2);
    }
}
