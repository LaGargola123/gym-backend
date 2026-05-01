package com.soft.gymbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Socios")
@Data
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(unique = true, nullable = false, length = 20)
    private String dni;

    @Column(length = 20)
    private String telefono;

    @Column(length = 150)
    private String email;

    private LocalDate fechaInscripcion;

    @Column(length = 20)
    private String estado = "activo";

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.fechaInscripcion == null)
            this.fechaInscripcion = LocalDate.now();
    }
}