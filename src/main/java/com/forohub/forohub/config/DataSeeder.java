package com.forohub.forohub.config;

import com.forohub.forohub.model.*;
import com.forohub.forohub.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;
import java.util.Set;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner initData(UsuarioRepository usuarioRepo,
                               RolRepository rolRepo,
                               CursoRepository cursoRepo,
                               TopicoRepository topicoRepo,
                               PasswordEncoder encoder) {
        return args -> {
            Rol roleUser = rolRepo.findByNombre("ROLE_USER").orElseGet(() -> rolRepo.save(new Rol("ROLE_USER")));
            rolRepo.findByNombre("ROLE_ADMIN").orElseGet(() -> rolRepo.save(new Rol("ROLE_ADMIN")));

            Usuario u = usuarioRepo.findByEmail("user@forohub.com").orElse(null);
            if (u == null) {
                u = new Usuario("Usuario Demo", "user@forohub.com", encoder.encode("123456"));
                u.setRoles(Set.of(roleUser));
                usuarioRepo.save(u);
            }

            Curso c1 = cursoRepo.findByNombre("Java").orElseGet(() -> cursoRepo.save(new Curso("Java")));
            Curso c2 = cursoRepo.findByNombre("Spring").orElseGet(() -> cursoRepo.save(new Curso("Spring")));

            if (topicoRepo.count() == 0) {
                topicoRepo.saveAll(List.of(
                        new Topico("Error con Spring Boot", "Mi app no arranca", u, c2),
                        new Topico("Duda JPA", "¿Cómo mapear OneToMany?", u, c2),
                        new Topico("Java Básico", "Tipos primitivos vs wrappers", u, c1)
                ));
            }
        };
    }
}
