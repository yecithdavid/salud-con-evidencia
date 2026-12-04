package com.saludconevidencia.dp.service;

import com.saludconevidencia.dp.entity.Cliente;
import com.saludconevidencia.dp.entity.DetallePedido;
import com.saludconevidencia.dp.entity.Pedido;
import com.saludconevidencia.dp.entity.Producto;
import com.saludconevidencia.dp.repository.DetallePedidoRepository;
import com.saludconevidencia.dp.repository.PedidoRepository;
import com.saludconevidencia.dp.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final DetallePedidoRepository detallePedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProductoRepository productoRepository,
                         DetallePedidoRepository detallePedidoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPedidosDeCliente(Cliente cliente) {
        if (cliente == null) {
            return pedidoRepository.findAll();
        }
        return listarPedidosDeCliente(cliente.getClienteId());
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPedidosDeCliente(Long clienteId) {
        if (clienteId == null) {
            return pedidoRepository.findAll();
        }
        return pedidoRepository.findAll().stream()
                .filter(p -> p.getCliente() != null && clienteId.equals(p.getCliente().getClienteId()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Pedido> obtenerTodosLosPedidos() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Double calcularVpTotal() {
        BigDecimal suma = detallePedidoRepository.findAll().stream()
                .map(DetallePedido::getPuntosVpTotal)
                .filter(vp -> vp != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return suma.doubleValue();
    }

    @Transactional(readOnly = true)
    public List<DetallePedido> obtenerDetallesDePedido(Long pedidoId) {
        if (pedidoId == null) {
            return List.of();
        }
        return detallePedidoRepository.findAll().stream()
                .filter(d -> d.getPedido() != null && pedidoId.equals(d.getPedido().getPedidoId()))
                .toList();
    }

    @Transactional
    public Pedido guardarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Transactional
    public Pedido guardarPedidoConMultiplesProductos(Pedido pedido,
                                                     List<Long> productoIds,
                                                     List<Integer> cantidades) {
        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        if (productoIds != null && !productoIds.isEmpty()) {
            List<DetallePedido> detalles = new ArrayList<>();
            for (int i = 0; i < productoIds.size(); i++) {
                Long productoId = productoIds.get(i);
                if (productoId == null) {
                    continue;
                }
                int cantidad = (cantidades != null && i < cantidades.size() && cantidades.get(i) != null)
                        ? cantidades.get(i)
                        : 1;
                if (cantidad <= 0) {
                    continue;
                }

                Producto producto = productoRepository.findById(productoId)
                        .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoId));

                BigDecimal cantidadBd = BigDecimal.valueOf(cantidad);
                BigDecimal precioUnitario = producto.getPrecioPvp() != null
                        ? producto.getPrecioPvp()
                        : (producto.getPrecioAbo() != null ? producto.getPrecioAbo() : BigDecimal.ZERO);
                BigDecimal puntosVp = producto.getPv() != null ? producto.getPv() : BigDecimal.ZERO;

                DetallePedido detalle = new DetallePedido();
                detalle.setPedido(pedidoGuardado);
                detalle.setProducto(producto);
                detalle.setCantidad(cantidad);
                detalle.setSubtotalPvp(precioUnitario.multiply(cantidadBd));
                detalle.setPuntosVpTotal(puntosVp.multiply(cantidadBd));
                detalles.add(detalle);
            }
            if (!detalles.isEmpty()) {
                detallePedidoRepository.saveAll(detalles);
            }
        }

        return pedidoGuardado;
    }

    @Transactional(readOnly = true)
    public Optional<Pedido> buscarPedidoPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Pedido obtenerPedidoPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    @Transactional
    public void eliminarPedido(Long id) {
        pedidoRepository.deleteById(id);
    }
}