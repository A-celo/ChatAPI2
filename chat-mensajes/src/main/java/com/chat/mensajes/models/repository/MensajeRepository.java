package com.chat.mensajes.models.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chat.mensajes.models.entity.Mensaje;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {

    List<Mensaje> findByUsuarioIdOrderByFechaAsc(Long usuarioId);

    List<Mensaje> findAllByOrderByFechaAsc();

}
