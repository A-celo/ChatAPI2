package com.chat.mensajes.models.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.chat.mensajes.clients.UsuarioClient;
import com.chat.mensajes.dto.UsuarioDTO;
import com.chat.mensajes.models.entity.Mensaje;
import com.chat.mensajes.models.repository.MensajeRepository;

import feign.FeignException;
import feign.RetryableException;

@Service
public class MensajeService {

    @Autowired
    private MensajeRepository repository;

    @Autowired
    private UsuarioClient usuarioClient;

    public List<Mensaje> listar() {
        return repository.findAllByOrderByFechaAsc();
    }

    public Optional<Mensaje> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Mensaje> buscarPorUsuario(Long usuarioId) {
        return repository.findByUsuarioIdOrderByFechaAsc(usuarioId);
    }

    public Mensaje guardar(Mensaje mensaje, Long usuarioId) {

        UsuarioDTO usuario;

        try {
            usuario = usuarioClient.buscarPorId(usuarioId);

        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Usuario no encontrado");

        } catch (FeignException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "No se pudo consultar el servicio de usuarios");
        }

        if (usuario == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Usuario no encontrado");
        }

        if (usuario.isBloqueado()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "El usuario esta bloqueado");
        }

        if (mensaje == null ||
                mensaje.getMensaje() == null ||
                mensaje.getMensaje().trim().isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El mensaje no puede estar vacio");
        }

        if (mensaje.getMensaje().trim().length() > 1000) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El mensaje supera los 1000 caracteres");
        }

        Mensaje nuevo = new Mensaje();

        nuevo.setUsuarioId(usuarioId);
        nuevo.setMensaje(mensaje.getMensaje().trim());
        nuevo.setFecha(LocalDateTime.now());

        return repository.save(nuevo);
    }
}
