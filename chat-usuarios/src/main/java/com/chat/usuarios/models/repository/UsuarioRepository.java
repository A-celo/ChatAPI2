package com.chat.usuarios.models.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chat.usuarios.models.entity.Usuario;

public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {

    boolean existsByNombreIgnoreCase(String nombre);

    Optional<Usuario> findByNombreIgnoreCase(String nombre);
}
