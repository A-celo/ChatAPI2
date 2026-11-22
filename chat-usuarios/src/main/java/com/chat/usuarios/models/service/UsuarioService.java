package com.chat.usuarios.models.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.chat.usuarios.models.entity.Usuario;
import com.chat.usuarios.models.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    // Listar todos los usuarios
    public List<Usuario> listar() {
        return repository.findAll();
    }

    // Buscar usuario por ID
    public Optional<Usuario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Bloquear usuario
    public Usuario bloquear(Long id) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"));

        usuario.setBloqueado(true);

        return repository.save(usuario);
    }

    // Desbloquear usuario
    public Usuario desbloquear(Long id) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"));

        usuario.setBloqueado(false);

        return repository.save(usuario);
    }
}
