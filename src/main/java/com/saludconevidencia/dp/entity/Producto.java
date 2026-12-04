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

    @Column(name = "sku_amway")
    private String skuAmway;

    private String nombre;

    private String linea;

    private BigDecimal pv; // Puntos

    private BigDecimal vn; // Volumen

    @Column(name = "precio_abo")
    private BigDecimal precioAbo;

    @Column(name = "precio_pvp")
    private BigDecimal precioPvp;

    public Producto() {
    }

    // Getters y Setters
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

    public BigDecimal getVn() {
        return vn;
    }

    public void setVn(BigDecimal vn) {
        this.vn = vn;
    }

    public BigDecimal getPrecioAbo() {
        return precioAbo;
    }

    public void setPrecioAbo(BigDecimal precioAbo) {
        this.precioAbo = precioAbo;
    }

    public BigDecimal getPrecioPvp() {
        return precioPvp;
    }

    public void setPrecioPvp(BigDecimal precioPvp) {
        this.precioPvp = precioPvp;
    }
}