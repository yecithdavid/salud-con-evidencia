package com.saludconevidencia.dp.controller;

import com.saludconevidencia.dp.entity.Pedido;
import com.saludconevidencia.dp.service.ClienteService;
import com.saludconevidencia.dp.service.PedidoService;
import com.saludconevidencia.dp.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProductoService productoService;

    @GetMapping("/pedidos")
    public String listarPedidos(Model model) {
        List<Pedido> listaPedidos = pedidoService.obtenerTodosLosPedidos();
        model.addAttribute("pedidos", listaPedidos);
        return "pedidos";
    }

    @GetMapping("/pedidos/nuevo")
    public String mostrarFormularioPedido(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("clientes", clienteService.obtenerTodosLosClientes());
        model.addAttribute("productos", productoService.obtenerTodosLosProductos());
        return "pedido_form";
    }

    @PostMapping("/pedidos")
    public String guardarPedido(@ModelAttribute("pedido") Pedido pedido) {
        pedidoService.guardarPedido(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/pedidos/eliminar/{id}")
    public String eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return "redirect:/pedidos";
    }
}