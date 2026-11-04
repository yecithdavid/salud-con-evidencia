package com.saludconevidencia.dp.controller;

import com.saludconevidencia.dp.entity.Producto;
import com.saludconevidencia.dp.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // Ruta para mostrar los productos en la página web
    @GetMapping("/productos")
    public String listarProductos(Model model) {
        List<Producto> listaProductos = productoService.obtenerTodosLosProductos();
        model.addAttribute("productos", listaProductos);
        return "productos"; // Renderiza productos.html
    }
}