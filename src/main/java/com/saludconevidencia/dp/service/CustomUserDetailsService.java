package com.saludconevidencia.dp.service;

import com.saludconevidencia.dp.entity.Permiso;
import com.saludconevidencia.dp.entity.Rol;
import com.saludconevidencia.dp.entity.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioService usuarioService;

    public CustomUserDetailsService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioService.buscarPorUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        List<GrantedAuthority> authorities = new ArrayList<>();

        Rol rol = usuario.getRol();
        if (rol != null && rol.getNombre() != null && !rol.getNombre().isBlank()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + rol.getNombre().trim()));

            if (rol.getPermisos() != null) {
                for (Permiso permiso : rol.getPermisos()) {
                    if (permiso != null && permiso.getNombre() != null && !permiso.getNombre().isBlank()) {
                        authorities.add(new SimpleGrantedAuthority(permiso.getNombre().trim()));
                    }
                }
            }
        }

        return new User(
                usuario.getUsername(),
                usuario.getPassword(),
                usuario.isActivo(),
                true,
                true,
                true,
                authorities
        );
    }
}