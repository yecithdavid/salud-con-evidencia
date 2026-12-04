package com.saludconevidencia.dp.controller;

import com.saludconevidencia.dp.entity.Usuario;
import com.saludconevidencia.dp.repository.RolRepository;
import com.saludconevidencia.dp.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioService usuarioService,
                             RolRepository rolRepository,
                             PasswordEncoder passwordEncoder) {
        this.usuarioService = usuarioService;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "usuarios";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        cargarFormulario(model, new Usuario());
        return "usuario_form";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con id: " + id));
        usuario.setPassword(""); // Evita mostrar el hash BCrypt en el formulario
        cargarFormulario(model, usuario);
        return "usuario_form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("usuario") Usuario usuario,
                          BindingResult result,
                          Model model) {

        boolean esEdicion = usuario.getId() != null;
        boolean passwordVacia = usuario.getPassword() == null || usuario.getPassword().isBlank();

        if (esEdicion && passwordVacia) {
            Usuario existente = usuarioService.buscarPorId(usuario.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con id: " + usuario.getId()));
            usuario.setPassword(existente.getPassword());

            // Si el único error de validación era por dejar la contraseña en blanco al editar, guardamos conservando el hash actual
            long erroresPassword = result.getFieldErrorCount("password");
            if (result.hasErrors() && result.getErrorCount() == erroresPassword) {
                existente.setUsername(usuario.getUsername());
                existente.setNombre(usuario.getNombre());
                existente.setApellidos(usuario.getApellidos());
                existente.setActivo(usuario.isActivo());
                existente.setRol(usuario.getRol());
                usuarioService.guardar(existente);
                return "redirect:/usuarios";
            }
        }

        if (result.hasErrors()) {
            usuario.setPassword("");
            cargarFormulario(model, usuario);
            return "usuario_form";
        }

        if (!usuario.getPassword().startsWith("$2a$") && !usuario.getPassword().startsWith("$2b$")) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios";
    }

    private void cargarFormulario(Model model, Usuario usuario) {
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolRepository.findAll());
    }
}