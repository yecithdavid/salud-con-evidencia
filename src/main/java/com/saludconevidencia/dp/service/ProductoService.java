package com.saludconevidencia.dp.service;

import com.saludconevidencia.dp.entity.Producto;
import com.saludconevidencia.dp.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodosLosProductos() {
        return productoRepository.findAll();
    }

    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto obtenerProductoPorId(Long id) {
        Optional<Producto> producto = productoRepository.findById(id);
        return producto.orElse(null);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }

    // Método que soluciona el error en el controlador para buscar productos
    public List<Producto> buscarProductosPorNombre(String nombre) {
        return productoRepository.buscarProductosPorNombre(nombre);
    }
}