package com.soft.gymbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagos")
@Data
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "socio_id", nullable = false)
    private Socio socio;

    @ManyToOne
    @JoinColumn(name = "membresia_id")
    private Membresia membresia;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @Column(length = 30)
    private String metodoPago;

    @Column(length = 100)
    private String concepto;

    @Column(length = 20)
    private String estado = "completado";

    private LocalDateTime fechaPago;

    @ManyToOne
    @JoinColumn(name = "registrado_por")
    private Usuario registradoPor;

    @PrePersist
    public void prePersist() {
        this.fechaPago = LocalDateTime.now();
    }
}