package com.saludconevidencia.dp.controller;

import com.saludconevidencia.dp.entity.Producto;
import com.saludconevidencia.dp.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/productos")
    public String listarProductos(Model model) {
        List<Producto> listaProductos = productoService.obtenerTodosLosProductos();
        model.addAttribute("productos", listaProductos);
        return "productos";
    }

    @GetMapping("/productos/nuevo")
    public String mostrarFormularioRegistrarProducto(Model model) {
        Producto producto = new Producto();
        model.addAttribute("producto", producto);
        return "producto_form";
    }

    @PostMapping("/productos")
    public String guardarProducto(@ModelAttribute("producto") Producto producto) {
        productoService.guardarProducto(producto);
        return "redirect:/productos";
    }

    // Ruta para mostrar el formulario de edición con los datos cargados
    @GetMapping("/productos/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Producto producto = productoService.obtenerProductoPorId(id);
        model.addAttribute("producto", producto);
        return "producto_form";
    }

    // Ruta para eliminar un producto
    @GetMapping("/productos/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return "redirect:/productos";
    }
}