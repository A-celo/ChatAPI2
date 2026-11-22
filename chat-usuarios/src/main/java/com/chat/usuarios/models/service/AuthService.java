package com.chat.usuarios.models.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.chat.usuarios.dto.LoginDTO;
import com.chat.usuarios.dto.RegistroDTO;
import com.chat.usuarios.dto.TokenDTO;
import com.chat.usuarios.models.entity.Usuario;
import com.chat.usuarios.models.repository.UsuarioRepository;
import com.chat.usuarios.security.JwtService;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private JwtService jwtService;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public Usuario registrar(RegistroDTO datos) {

        if (datos.getNombre() == null ||
                datos.getNombre().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre es obligatorio");
        }

        if (datos.getPassword() == null ||
                datos.getPassword().length() < 8) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La contrasena debe tener al menos 8 caracteres");
        }

        String nombre = datos.getNombre().trim();

        if (repository.existsByNombreIgnoreCase(nombre)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El nombre ya existe");
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setPasswordHash(
                encoder.encode(datos.getPassword()));
        usuario.setBloqueado(false);

        return repository.save(usuario);
    }

    public TokenDTO login(LoginDTO datos) {

        if (datos.getNombre() == null ||
                datos.getPassword() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nombre y contrasena obligatorios");
        }

        Usuario usuario = repository
                .findByNombreIgnoreCase(datos.getNombre().trim())
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Credenciales incorrectas"));

        if (usuario.getPasswordHash() == null ||
                !encoder.matches(
                    datos.getPassword(),
                    usuario.getPasswordHash())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales incorrectas");
        }

        if (usuario.isBloqueado()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "El usuario esta bloqueado");
        }

        String token =
                jwtService.generarToken(usuario.getId());

        return new TokenDTO(token);
    }
}
