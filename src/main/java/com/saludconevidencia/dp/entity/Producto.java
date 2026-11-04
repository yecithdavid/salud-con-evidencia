package com.saludconevidencia.dp.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "producto_id")
    private Long productoId;

    @Column(name = "sku_amway", nullable = false, unique = true, length = 50)
    private String skuAmway;

    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;

    @Column(name = "linea", nullable = false, length = 100)
    private String linea;

    @Column(name = "pv", nullable = false, precision = 10, scale = 2)
    private BigDecimal pv; // Puntos de Valor

    @Column(name = "bv", nullable = false, precision = 10, scale = 2)
    private BigDecimal bv; // Volumen de Negocio

    @Column(name = "precio_pvp", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioPvp; // Precio de Venta al Público

    @Column(name = "precio_coste_abo", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioCosteAbo; // Precio con descuento de distribuidor

    @Column(name = "porcentaje_iva", nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeIva;

    @Column(name = "registro_sanitario", length = 100)
    private String registroSanitario;

    // --- CONSTRUCTORES ---
    public Producto() {
    }

    public Producto(String skuAmway, String nombre, String linea, BigDecimal pv, BigDecimal bv,
                    BigDecimal precioPvp, BigDecimal precioCosteAbo, BigDecimal porcentajeIva, String registroSanitario) {
        this.skuAmway = skuAmway;
        this.nombre = nombre;
        this.linea = linea;
        this.pv = pv;
        this.bv = bv;
        this.precioPvp = precioPvp;
        this.precioCosteAbo = precioCosteAbo;
        this.porcentajeIva = porcentajeIva;
        this.registroSanitario = registroSanitario;
    }

    // --- GETTERS Y SETTERS ---

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public String getSkuAmway() {
        return skuAmway;
    }

    public void setSkuAmway(String skuAmway) {
        this.skuAmway = skuAmway;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public BigDecimal getPv() {
        return pv;
    }

    public void setPv(BigDecimal pv) {
        this.pv = pv;
    }

    public BigDecimal getBv() {
        return bv;
    }

    public void setBv(BigDecimal bv) {
        this.bv = bv;
    }

    public BigDecimal getPrecioPvp() {
        return precioPvp;
    }

    public void setPrecioPvp(BigDecimal precioPvp) {
        this.precioPvp = precioPvp;
    }

    public BigDecimal getPrecioCosteAbo() {
        return precioCosteAbo;
    }

    public void setPrecioCosteAbo(BigDecimal precioCosteAbo) {
        this.precioCosteAbo = precioCoste_abo;
    }

    public BigDecimal getPorcentajeIva() {
        return porcentajeIva;
    }

    public void setPorcentajeIva(BigDecimal porcentajeIva) {
        this.porcentajeIva = porcentajeIva;
    }

    public String getRegistroSanitario() {
        return registroSanitario;
    }

    public void setRegistroSanitario(String registroSanitario) {
        this.registroSanitario = registroSanitario;
    }
}