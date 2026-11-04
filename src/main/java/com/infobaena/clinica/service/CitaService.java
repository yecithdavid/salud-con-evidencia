package com.infobaena.clinica.service;

import com.infobaena.clinica.entity.Cita;
import com.infobaena.clinica.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    public List<Cita> listarTodas() {
        return citaRepository.findAll();
    }

    public void guardar(Cita cita) {
        citaRepository.save(cita);
    }

    public Optional<Cita> buscarPorId(Long id) {
        return citaRepository.findById(id);
    }

    public void eliminar(Long id) {
        citaRepository.deleteById(id);
    }
}