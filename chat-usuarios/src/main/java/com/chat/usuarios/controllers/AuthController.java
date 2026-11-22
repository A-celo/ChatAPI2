package com.chat.usuarios.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.chat.usuarios.dto.LoginDTO;
import com.chat.usuarios.dto.RegistroDTO;
import com.chat.usuarios.dto.TokenDTO;
import com.chat.usuarios.models.entity.Usuario;
import com.chat.usuarios.models.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario registrar(
            @RequestBody RegistroDTO datos) {

        return service.registrar(datos);
    }

    @PostMapping("/login")
    public TokenDTO login(
            @RequestBody LoginDTO datos) {

        return service.login(datos);
    }
}
