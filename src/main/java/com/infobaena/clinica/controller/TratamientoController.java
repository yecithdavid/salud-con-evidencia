package com.infobaena.clinica.controller;

import com.infobaena.clinica.entity.Tratamiento;
import com.infobaena.clinica.service.TratamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tratamientos")
public class TratamientoController {

    @Autowired
    private TratamientoService tratamientoService;

    @GetMapping
    public String listarTratamientos(Model model) {
        model.addAttribute("tratamientos", tratamientoService.listarTodos());
        return "tratamientos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("tratamiento", new Tratamiento());
        return "formulario-tratamiento";
    }

    @PostMapping("/guardar")
    public String guardarTratamiento(@ModelAttribute Tratamiento tratamiento) {
        tratamientoService.guardar(tratamiento);
        return "redirect:/tratamientos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarTratamiento(@PathVariable Long id) {
        tratamientoService.eliminar(id);
        return "redirect:/tratamientos";
    }

    @GetMapping("/editar/{id}")
    public String editarTratamiento(@PathVariable Long id, Model model) {
        tratamientoService.buscarPorId(id).ifPresent(t -> model.addAttribute("tratamiento", t));
        return "formulario-tratamiento";
    }
}