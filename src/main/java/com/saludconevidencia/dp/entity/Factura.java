package com.saludconevidencia.dp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "factura")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "factura_id")
    private Long facturaId;

    @Column(name = "numero_factura", nullable = false, length = 255)
    private String numeroFactura;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision;

    @Column(name = "total_factura")
    private Double totalFactura;

    @OneToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;
    }
