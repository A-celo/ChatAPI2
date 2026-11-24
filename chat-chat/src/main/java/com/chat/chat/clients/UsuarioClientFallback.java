package com.chat.chat.clients;

import org.springframework.stereotype.Component;

import com.chat.chat.models.dto.UsuarioDTO;


@Component
public class UsuarioClientFallback implements UsuarioClient {

    @Override
    public UsuarioDTO buscarPorId(Long id) {

        UsuarioDTO usuario = new UsuarioDTO();

        usuario.setId(id);
        usuario.setNombre("Usuario no disponible");
        usuario.setBloqueado(false);

        return usuario;
    }

    @Override
    public UsuarioDTO buscarConTimeout(Long id) {

        UsuarioDTO usuario = new UsuarioDTO();

        usuario.setId(id);
        usuario.setNombre("Tiempo de espera agotado");
        usuario.setBloqueado(false);

        return usuario;
    }
}
