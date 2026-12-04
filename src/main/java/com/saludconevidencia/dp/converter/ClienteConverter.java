package com.saludconevidencia.dp.converter;

import com.saludconevidencia.dp.entity.Cliente;
import com.saludconevidencia.dp.repository.ClienteRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ClienteConverter implements Converter<String, Cliente> {

    private final ClienteRepository clienteRepository;

    public ClienteConverter(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        try {
            Long id = Long.valueOf(source.trim());
            return clienteRepository.findById(id).orElse(null);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}