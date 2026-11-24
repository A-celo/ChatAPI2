package com.chat.chat.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.chat.chat.models.dto.UsuarioDTO;

@FeignClient(name = "chat-usuarios", fallback = UsuarioClientFallback.class)
public interface UsuarioClient {

	@GetMapping("/usuarios/{id}")
	UsuarioDTO buscarPorId(@PathVariable("id") Long id);

	@GetMapping("/usuarios/{id}/timeout")
	UsuarioDTO buscarConTimeout(@PathVariable("id") Long id);

}
