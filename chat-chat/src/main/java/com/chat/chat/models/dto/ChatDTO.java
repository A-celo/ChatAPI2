package com.chat.chat.models.dto;

import java.time.LocalDateTime;

public class ChatDTO {

    private Long id;
    private String usuario;
    private String mensaje;
    private LocalDateTime fecha;

    public ChatDTO() {
    }

    public ChatDTO(Long id, String usuario,
                   String mensaje, LocalDateTime fecha) {
        this.id = id;
        this.usuario = usuario;
        this.mensaje = mensaje;
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
