package com.infobaena.clinica.controller;

import com.infobaena.clinica.entity.Cita;
import com.infobaena.clinica.service.CitaService;
import com.infobaena.clinica.service.PacienteService;
import com.infobaena.clinica.service.TratamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private TratamientoService tratamientoService;

    @GetMapping
    public String listarCitas(Model model) {
        model.addAttribute("citas", citaService.listarTodas());
        return "citas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("pacientes", pacienteService.listarTodos());
        model.addAttribute("tratamientos", tratamientoService.listarTodos());
        return "formulario-cita";
    }

    @PostMapping("/guardar")
    public String guardarCita(@ModelAttribute Cita cita) {
        citaService.guardar(cita);
        return "redirect:/citas";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarCita(@PathVariable Long id) {
        citaService.eliminar(id);
        return "redirect:/citas";
    }

    @GetMapping("/editar/{id}")
    public String editarCita(@PathVariable Long id, Model model) {
        citaService.buscarPorId(id).ifPresent(c -> model.addAttribute("cita", c));
        model.addAttribute("pacientes", pacienteService.listarTodos());
        model.addAttribute("tratamientos", tratamientoService.listarTodos());
        return "formulario-cita";
    }
}