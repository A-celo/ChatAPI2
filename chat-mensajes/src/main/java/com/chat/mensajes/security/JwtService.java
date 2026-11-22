package com.chat.mensajes.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    public Long validarToken(String autorizacion) {

        if (autorizacion == null ||
                !autorizacion.startsWith("Bearer ")) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Token obligatorio");
        }

        String token = autorizacion.substring(7).trim();

        try {

            Algorithm algoritmo = Algorithm.HMAC256(secret);

            JWTVerifier verificador = JWT.require(algoritmo)
                    .build();

            DecodedJWT jwt = verificador.verify(token);

            return Long.valueOf(jwt.getSubject());

        } catch (JWTVerificationException |
                 NumberFormatException e) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Token invalido o expirado");
        }
    }
}
