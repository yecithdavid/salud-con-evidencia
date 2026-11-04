package com.infobaena.clinica.service;

import com.infobaena.clinica.entity.Tratamiento;
import com.infobaena.clinica.repository.TratamientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TratamientoService {

    @Autowired
    private TratamientoRepository tratamientoRepository;

    public List<Tratamiento> listarTodos() {
        return tratamientoRepository.findAll();
    }

    public void guardar(Tratamiento tratamiento) {
        tratamientoRepository.save(tratamiento);
    }

    public Optional<Tratamiento> buscarPorId(Long id) {
        return tratamientoRepository.findById(id);
    }

    public void eliminar(Long id) {
        tratamientoRepository.deleteById(id);
    }
}