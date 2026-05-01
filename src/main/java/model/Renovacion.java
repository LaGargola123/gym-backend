package com.soft.gymbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "renovaciones")
@Data
public class Renovacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "socio_id", nullable = false)
    private Socio socio;

    @ManyToOne
    @JoinColumn(name = "membresia_id")
    private Membresia membresia;

    @Column(length = 100)
    private String planAnterior;

    @Column(length = 100)
    private String planNuevo;

    private LocalDate fechaVencimiento;

    @Column(length = 255)
    private String observaciones;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}