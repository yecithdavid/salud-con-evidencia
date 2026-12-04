package com.saludconevidencia.dp.controller;

import com.saludconevidencia.dp.entity.Cliente;
import com.saludconevidencia.dp.entity.Pedido;
import com.saludconevidencia.dp.service.ClienteService;
import com.saludconevidencia.dp.service.PedidoService;
import com.saludconevidencia.dp.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final ClienteService clienteService;
    private final ProductoService productoService;

    public PedidoController(PedidoService pedidoService,
                            ClienteService clienteService,
                            ProductoService productoService) {
        this.pedidoService = pedidoService;
        this.clienteService = clienteService;
        this.productoService = productoService;
    }

    @GetMapping
    public String listarPedidos(Model model) {
        model.addAttribute("pedidos", pedidoService.listarPedidosDeCliente((Cliente) null));
        return "pedidos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoPedido(Model model) {
        cargarDatosFormulario(model, new Pedido(), Collections.emptyList(), Collections.emptyList());
        return "pedido_form";
    }

    @PostMapping("/guardar")
    public String guardarPedido(@Valid @ModelAttribute("pedido") Pedido pedido,
                                BindingResult result,
                                @RequestParam(required = false) List<Long> productoIds,
                                @RequestParam(required = false) List<Integer> cantidades,
                                Model model) {

        List<Long> idsSeleccionados = productoIds != null ? productoIds : Collections.emptyList();
        List<Integer> cantidadesIngresadas = cantidades != null ? cantidades : Collections.emptyList();

        boolean hayProductosSeleccionados = !idsSeleccionados.isEmpty();
        boolean hayCantidadesValidas = hayProductosSeleccionados
                && cantidadesIngresadas.size() == idsSeleccionados.size()
                && cantidadesIngresadas.stream().anyMatch(cant -> cant != null && cant > 0);

        if (!hayProductosSeleccionados || !hayCantidadesValidas) {
            result.reject("productos.requeridos", "Selecciona al menos un producto con cantidad mayor que cero.");
        }

        if (result.hasErrors()) {
            cargarDatosFormulario(model, pedido, idsSeleccionados, cantidadesIngresadas);
            return "pedido_form";
        }

        pedidoService.guardarPedidoConMultiplesProductos(pedido, idsSeleccionados, cantidadesIngresadas);
        return "redirect:/consultas?filtroTipo=pedidos";
    }

    private void cargarDatosFormulario(Model model,
                                       Pedido pedido,
                                       List<Long> productoIds,
                                       List<Integer> cantidades) {
        model.addAttribute("pedido", pedido);
        model.addAttribute("clientes", clienteService.obtenerTodosLosClientes());
        model.addAttribute("productos", productoService.obtenerTodosLosProductos());
        model.addAttribute("productoIdsSeleccionados", productoIds);
        model.addAttribute("cantidadesIngresadas", cantidades);
    }
}