package com.saludconevidencia.dp.controller;

import com.saludconevidencia.dp.entity.Cliente;
import com.saludconevidencia.dp.entity.Pedido;
import com.saludconevidencia.dp.entity.Producto;
import com.saludconevidencia.dp.service.ClienteService;
import com.saludconevidencia.dp.service.PedidoService;
import com.saludconevidencia.dp.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Controller
public class ConsultaController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProductoService productoService;

    @GetMapping("/consultas")
    public String mostrarPanelConsultas(
            @RequestParam(required = false) Long clienteId,
            @RequestParam(required = false) String filtroTipo,
            @RequestParam(required = false) String textoBusqueda,
            Model model) {

        model.addAttribute("clientes", clienteService.obtenerTodosLosClientes());

        Double totalVp = pedidoService.calcularVpTotal();
        String totalVpFormatted = (totalVp != null) ? String.format(Locale.US, "%.2f", totalVp) : "0.00";
        model.addAttribute("totalVpGlobal", totalVpFormatted);

        model.addAttribute("filtroTipo", filtroTipo);
        model.addAttribute("clienteSeleccionadoId", clienteId);
        model.addAttribute("textoBusqueda", textoBusqueda);

        boolean esPedidos = "pedidos".equals(filtroTipo);
        boolean esClientes = "clientes".equals(filtroTipo);
        boolean esProductos = "productos".equals(filtroTipo);

        model.addAttribute("esPedidos", esPedidos);
        model.addAttribute("esClientes", esClientes);
        model.addAttribute("esProductos", esProductos);

        List<Pedido> pedidosFiltrados = null;
        List<Cliente> clientesFiltrados = null;
        List<Producto> productosFiltrados = null;

        if (esPedidos && clienteId != null) {
            pedidosFiltrados = pedidoService.listarPedidosDeCliente(clienteId);
        } else if (esClientes && textoBusqueda != null && !textoBusqueda.trim().isEmpty()) {
            clientesFiltrados = clienteService.buscarClientes(textoBusqueda.trim());
        } else if (esProductos && textoBusqueda != null && !textoBusqueda.trim().isEmpty()) {
            productosFiltrados = productoService.buscarProductosPorNombre(textoBusqueda.trim());
        }

        model.addAttribute("pedidosFiltrados", pedidosFiltrados);
        model.addAttribute("clientesFiltrados", clientesFiltrados);
        model.addAttribute("productosFiltrados", productosFiltrados);

        return "consultas";
    }

    @GetMapping("/pedidos/editar/{id}")
    public String mostrarFormularioEditarPedido(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.obtenerPedidoPorId(id);
        if (pedido == null) {
            return "redirect:/consultas";
        }
        model.addAttribute("pedido", pedido);
        model.addAttribute("clientes", clienteService.obtenerTodosLosClientes());
        model.addAttribute("productos", productoService.obtenerTodosLosProductos());
        model.addAttribute("detalles", pedidoService.obtenerDetallesDePedido(id));
        return "editar-pedido";
    }

    @PostMapping("/pedidos/actualizar")
    public String actualizarPedido(@ModelAttribute Pedido pedido,
                                   @RequestParam(required = false) List<Long> productoIds,
                                   @RequestParam(required = false) List<Integer> cantidades) {

        pedidoService.guardarPedidoConMultiplesProductos(pedido, productoIds, cantidades);

        Pedido pedidoActualizado = pedido.getPedidoId() != null
                ? pedidoService.obtenerPedidoPorId(pedido.getPedidoId())
                : null;
        Long clienteId = (pedidoActualizado != null && pedidoActualizado.getCliente() != null)
                ? pedidoActualizado.getCliente().getClienteId() : 0L;

        return "redirect:/consultas?filtroTipo=pedidos&clienteId=" + clienteId;
    }

    @GetMapping("/pedidos/detalle/{id}")
    public String verDetallePedido(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.obtenerPedidoPorId(id);
        if (pedido == null) {
            return "redirect:/consultas";
        }
        model.addAttribute("pedido", pedido);
        model.addAttribute("detalles", pedidoService.obtenerDetallesDePedido(id));
        return "detalle-pedido";
    }

    @GetMapping("/pedidos/factura/{id}")
    public String verFacturaPedido(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoService.obtenerPedidoPorId(id);
        if (pedido == null) {
            return "redirect:/consultas";
        }
        model.addAttribute("pedido", pedido);
        model.addAttribute("numeroFactura", String.format("FAC-%d-%04d", LocalDate.now().getYear(), id));
        return "factura";
    }
}