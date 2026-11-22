package com.chat.mensajes.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.chat.mensajes.models.entity.Mensaje;
import com.chat.mensajes.models.service.MensajeService;
import com.chat.mensajes.security.JwtService;

@RestController
@RequestMapping("/mensajes")
public class MensajeController {

    @Autowired
    private MensajeService service;

    @Autowired
    private JwtService jwtService;

    @GetMapping
    public List<Mensaje> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mensaje> buscarPorId(
            @PathVariable("id") Long id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Mensaje> buscarPorUsuario(
            @PathVariable("usuarioId") Long usuarioId) {

        return service.buscarPorUsuario(usuarioId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mensaje guardar(
            @RequestHeader(value = "Authorization",
                           required = false) String autorizacion,
            @RequestBody Mensaje mensaje) {

        Long usuarioId = jwtService.validarToken(autorizacion);

        return service.guardar(mensaje, usuarioId);
    }
}
