package com.minimarket.config;

import com.minimarket.entity.Rol;
import com.minimarket.entity.Usuario;
import com.minimarket.repository.RolRepository;
import com.minimarket.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(RolRepository rolRepository, UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            Rol adminRol = rolRepository.findByNombre("ROLE_ADMIN").orElseGet(() -> {
                Rol rol = new Rol();
                rol.setNombre("ROLE_ADMIN");
                return rolRepository.save(rol);
            });

            Rol empleadoRol = rolRepository.findByNombre("ROLE_EMPLEADO").orElseGet(() -> {
                Rol rol = new Rol();
                rol.setNombre("ROLE_EMPLEADO");
                return rolRepository.save(rol);
            });

            Rol clienteRol = rolRepository.findByNombre("ROLE_CLIENTE").orElseGet(() -> {
                Rol rol = new Rol();
                rol.setNombre("ROLE_CLIENTE");
                return rolRepository.save(rol);
            });

            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                Usuario usuario = new Usuario();
                usuario.setUsername("admin");
                usuario.setPassword(passwordEncoder.encode("admin123"));
                usuario.setRoles(Set.of(adminRol));
                usuarioRepository.save(usuario);
            }

            if (usuarioRepository.findByUsername("empleado").isEmpty()) {
                Usuario usuario = new Usuario();
                usuario.setUsername("empleado");
                usuario.setPassword(passwordEncoder.encode("empleado123"));
                usuario.setRoles(Set.of(empleadoRol));
                usuarioRepository.save(usuario);
            }

            if (usuarioRepository.findByUsername("cliente").isEmpty()) {
                Usuario usuario = new Usuario();
                usuario.setUsername("cliente");
                usuario.setPassword(passwordEncoder.encode("cliente123"));
                usuario.setRoles(Set.of(clienteRol));
                usuarioRepository.save(usuario);
            }
        };
    }
}
