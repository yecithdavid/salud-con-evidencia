package com.saludconevidencia.dp.converter;

import com.saludconevidencia.dp.entity.Rol;
import com.saludconevidencia.dp.repository.RolRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class RolConverter implements Converter<String, Rol> {

    private final RolRepository rolRepository;

    public RolConverter(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public Rol convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }
        try {
            Long id = Long.valueOf(source.trim());
            return rolRepository.findById(id).orElse(null);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}