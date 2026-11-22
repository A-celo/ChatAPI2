package com.chat.chat.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.chat.chat.models.dto.MensajeDTO;

@FeignClient(name = "chat-mensajes")
public interface MensajeClient {

    @GetMapping("/mensajes")
    List<MensajeDTO> listar();

    @GetMapping("/mensajes/usuario/{usuarioId}")
    List<MensajeDTO> buscarPorUsuario(
            @PathVariable("usuarioId") Long usuarioId);

}
