package com.saludconevidencia.dp.security;

import com.saludconevidencia.dp.entity.Permiso;
import com.saludconevidencia.dp.entity.Rol;
import com.saludconevidencia.dp.entity.Usuario;
import com.saludconevidencia.dp.repository.PermisoRepository;
import com.saludconevidencia.dp.repository.RolRepository;
import com.saludconevidencia.dp.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class InicializadorSeguridad implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final PermisoRepository permisoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public InicializadorSeguridad(RolRepository rolRepository,
                                  PermisoRepository permisoRepository,
                                  UsuarioRepository usuarioRepository,
                                  PasswordEncoder passwordEncoder) {
        this.rolRepository = rolRepository;
        this.permisoRepository = permisoRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        inicializarDatosSeguridad();
    }

    @Transactional
    protected void inicializarDatosSeguridad() {
        List<PermisoSeed> permisosSeed = obtenerPermisosSeed();
        for (PermisoSeed seed : permisosSeed) {
            crearPermisoSiNoExiste(permisoRepository, seed);
        }

        Rol rolAdmin = crearRolSiNoExiste(rolRepository, "ROLE_ADMIN", "Administrador del sistema");
        Rol rolUsuario = crearRolSiNoExiste(rolRepository, "ROLE_USER", "Usuario estándar");

        asignarPermisosSiFaltan(rolRepository, permisoRepository, rolAdmin, permisosSeed);
        asignarPermisosSiFaltan(rolRepository, permisoRepository, rolUsuario, List.of());

        crearUsuarioSiNoExiste(usuarioRepository, passwordEncoder, "admin", "admin123", Set.of(rolAdmin));
    }

    private Rol crearRolSiNoExiste(RolRepository repo, String nombre, String descripcion) {
        return repo.findByNombre(nombre).orElseGet(() -> {
            Rol rol = new Rol();
            rol.setNombre(nombre);
            return repo.save(rol);
        });
    }

    private void crearPermisoSiNoExiste(PermisoRepository repo, PermisoSeed seed) {
        if (repo.findByNombre(seed.nombre()).isEmpty()) {
            Permiso permiso = new Permiso();
            permiso.setNombre(seed.nombre());
            permiso.setDescripcion(seed.descripcion());
            permiso.setModulo(seed.modulo());
            repo.save(permiso);
        }
    }

    private void asignarPermisosSiFaltan(RolRepository rolRepo,
                                         PermisoRepository permisoRepo,
                                         Rol rol,
                                         List<PermisoSeed> permisosSeed) {
        Set<Permiso> permisosActuales = new HashSet<>(rol.getPermisos());
        boolean modificado = false;

        for (PermisoSeed seed : permisosSeed) {
            Permiso permiso = permisoRepo.findByNombre(seed.nombre()).orElse(null);
            if (permiso != null && permisosActuales.add(permiso)) {
                modificado = true;
            }
        }

        if (modificado) {
            rol.setPermisos(permisosActuales);
            rolRepo.save(rol);
        }
    }

    private void crearUsuarioSiNoExiste(UsuarioRepository repo,
                                        PasswordEncoder encoder,
                                        String username,
                                        String rawPassword,
                                        Set<Rol> roles) {
        if (repo.findByUsername(username).isEmpty()) {
            Usuario usuario = new Usuario();
            usuario.setUsername(username);
            usuario.setPassword(encoder.encode(rawPassword));
            repo.save(usuario);
        }
    }

    private List<PermisoSeed> obtenerPermisosSeed() {
        return List.of(
                new PermisoSeed("VER_PEDIDOS", "Permite ver pedidos", "PEDIDOS"),
                new PermisoSeed("CREAR_PEDIDOS", "Permite crear pedidos", "PEDIDOS"),
                new PermisoSeed("VER_PRODUCTOS", "Permite ver productos", "PRODUCTOS"),
                new PermisoSeed("VER_CLIENTES", "Permite ver clientes", "CLIENTES"),
                new PermisoSeed("VER_USUARIOS", "Permite gestionar usuarios", "USUARIOS")
        );
    }

    public record PermisoSeed(String nombre, String descripcion, String modulo) {
    }
}