package com.chat.usuarios.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.chat.usuarios.models.entity.Usuario;
import com.chat.usuarios.models.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

	@Autowired
	private UsuarioService service;

	// Listar todos los usuarios
	@GetMapping
	public List<Usuario> listar() {
		return service.listar();
	}

	// Buscar un usuario por ID
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> buscarPorId(@PathVariable("id") Long id) {

		return service.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping("/{id}/timeout")
	public ResponseEntity<Usuario> buscarConTimeout(@PathVariable("id") Long id) throws InterruptedException {

		// Simular una respuesta lenta de 10 segundos
		Thread.sleep(10000);

		return service.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

}
