package com.chat.usuarios.models.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminService {

    @Value("${admin.secret}")
    private String adminSecret;

    public void validarAdministrador(String claveRecibida) {

        if (claveRecibida == null ||
                !MessageDigest.isEqual(
                    claveRecibida.getBytes(StandardCharsets.UTF_8),
                    adminSecret.getBytes(StandardCharsets.UTF_8))) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No tienes permisos de administrador");
        }
    }
}
