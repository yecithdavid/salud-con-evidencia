package com.saludconevidencia.dp.service;

import com.saludconevidencia.dp.entity.Cliente;
import com.saludconevidencia.dp.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional(readOnly = true)
    public List<Cliente> obtenerTodosLosClientes() {
        return clienteRepository.findAll();
    }

    @Transactional
    public Cliente guardarCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Transactional(readOnly = true)
    public Cliente obtenerClientePorId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.orElse(null);
    }

    @Transactional
    public void eliminarCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Cliente> buscarClientes(String texto) {
        return clienteRepository.buscarClientes(texto);
    }

    // Sobrecarga de compatibilidad
    @Transactional(readOnly = true)
    public List<Cliente> buscarClientes(String nombre, String correo) {
        String termino = (nombre != null && !nombre.isEmpty()) ? nombre : correo;
        return clienteRepository.buscarClientes(termino);
    }
}