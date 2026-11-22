package com.chat.usuarios.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chat.usuarios.models.entity.Usuario;
import com.chat.usuarios.models.service.AdminService;
import com.chat.usuarios.models.service.UsuarioService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private AdminService adminService;

    // Bloquear usuario
    @PutMapping("/usuarios/{id}/bloquear")
    public Usuario bloquear(
            @PathVariable("id") Long id,
            @RequestHeader(value = "X-Admin-Key",
                           required = false) String clave) {

        adminService.validarAdministrador(clave);

        return usuarioService.bloquear(id);
    }

    // Desbloquear usuario
    @PutMapping("/usuarios/{id}/desbloquear")
    public Usuario desbloquear(
            @PathVariable("id") Long id,
            @RequestHeader(value = "X-Admin-Key",
                           required = false) String clave) {

        adminService.validarAdministrador(clave);

        return usuarioService.desbloquear(id);
    }
}
