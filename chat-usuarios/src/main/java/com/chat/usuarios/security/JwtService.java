package com.chat.usuarios.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    public String generarToken(Long usuarioId) {

        Date ahora = new Date();

        Date expiracion =
                new Date(ahora.getTime() + expiration);

        return JWT.create()
                .withSubject(usuarioId.toString())
                .withIssuedAt(ahora)
                .withExpiresAt(expiracion)
                .sign(Algorithm.HMAC256(secret));
    }
}
