package com.soft.gymbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "correos_enviados")
@Data
public class CorreoEnviado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "socio_id")
    private Socio socio;

    @Column(nullable = false, length = 150)
    private String emailDestino;

    @Column(length = 255)
    private String asunto;

    @Column(columnDefinition = "TEXT")
    private String cuerpo;

    @Column(length = 30)
    private String estado = "enviado";

    private LocalDateTime fechaEnvio;

    @ManyToOne
    @JoinColumn(name = "enviado_por")
    private Usuario enviadoPor;

    @PrePersist
    public void prePersist() {
        this.fechaEnvio = LocalDateTime.now();
    }
}