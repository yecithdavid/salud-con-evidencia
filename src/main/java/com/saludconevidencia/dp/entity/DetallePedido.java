package com.saludconevidencia.dp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detalle_id")
    private Long detallePedidoId;

    @NotNull(message = "El pedido asociado es obligatorio")
    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @NotNull(message = "El producto es obligatorio")
    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    @Column(nullable = false)
    private Integer cantidad;

    @NotNull(message = "Los puntos VP totales son obligatorios")
    @DecimalMin(value = "0.0", inclusive = true, message = "Los puntos VP totales no pueden ser negativos")
    @Column(name = "puntos_vp_total", nullable = false)
    private BigDecimal puntosVpTotal;

    @NotNull(message = "El subtotal PVP es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El subtotal PVP no puede ser negativo")
    @Column(name = "subtotal_pvp", nullable = false)
    private BigDecimal subtotalPvp;

    public DetallePedido() {
    }

    public Long getDetallePedidoId() {
        return detallePedidoId;
    }

    public void setDetallePedidoId(Long detallePedidoId) {
        this.detallePedidoId = detallePedidoId;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPuntosVpTotal() {
        return puntosVpTotal;
    }

    public void setPuntosVpTotal(BigDecimal puntosVpTotal) {
        this.puntosVpTotal = puntosVpTotal;
    }

    public BigDecimal getSubtotalPvp() {
        return subtotalPvp;
    }

    public void setSubtotalPvp(BigDecimal subtotalPvp) {
        this.subtotalPvp = subtotalPvp;
    }
}