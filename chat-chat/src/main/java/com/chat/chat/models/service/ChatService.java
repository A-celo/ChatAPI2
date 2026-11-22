package com.chat.chat.models.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chat.chat.clients.UsuarioClient;
import com.chat.chat.clients.MensajeClient;
import com.chat.chat.models.dto.ChatDTO;
import com.chat.chat.models.dto.MensajeDTO;
import com.chat.chat.models.dto.UsuarioDTO;

@Service
public class ChatService {

    @Autowired
    private UsuarioClient usuarioClient;

    @Autowired
    private MensajeClient mensajeClient;

    public List<ChatDTO> listarChat() {

        List<MensajeDTO> mensajes = mensajeClient.listar();
        List<ChatDTO> chat = new ArrayList<>();

        for (MensajeDTO mensaje : mensajes) {

            UsuarioDTO usuario =
                    usuarioClient.buscarPorId(mensaje.getUsuarioId());

            ChatDTO respuesta = new ChatDTO(
                    mensaje.getId(),
                    usuario.getNombre(),
                    mensaje.getMensaje(),
                    mensaje.getFecha()
            );

            chat.add(respuesta);
        }

        return chat;
    }

    public List<ChatDTO> chatPorUsuario(Long usuarioId) {

        List<MensajeDTO> mensajes =
                mensajeClient.buscarPorUsuario(usuarioId);

        List<ChatDTO> chat = new ArrayList<>();

        for (MensajeDTO mensaje : mensajes) {

            UsuarioDTO usuario =
                    usuarioClient.buscarPorId(mensaje.getUsuarioId());

            ChatDTO respuesta = new ChatDTO(
                    mensaje.getId(),
                    usuario.getNombre(),
                    mensaje.getMensaje(),
                    mensaje.getFecha()
            );

            chat.add(respuesta);
        }

        return chat;
    }
}
