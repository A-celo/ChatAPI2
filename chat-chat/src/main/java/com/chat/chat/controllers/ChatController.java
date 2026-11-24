package com.chat.chat.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chat.chat.clients.UsuarioClient;
import com.chat.chat.models.dto.ChatDTO;
import com.chat.chat.models.dto.UsuarioDTO;
import com.chat.chat.models.service.ChatService;

@RestController
@RequestMapping("/chat")
public class ChatController {

	@Autowired
	private ChatService service;

	@GetMapping
	public List<ChatDTO> listarChat() {
		return service.listarChat();
	}

	@GetMapping("/usuario/{id}")
	public List<ChatDTO> chatPorUsuario(@PathVariable("id") Long id) {
		return service.chatPorUsuario(id);
	}

	@Autowired
	private UsuarioClient usuarioClient;

	@GetMapping("/timeout/{id}")
	public UsuarioDTO probarTimeout(@PathVariable("id") Long id) {

		return usuarioClient.buscarConTimeout(id);
	}

}
