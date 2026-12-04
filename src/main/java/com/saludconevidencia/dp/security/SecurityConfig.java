package com.saludconevidencia.dp.security;

import com.saludconevidencia.dp.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final AuditoriaLogin auditoriaLogin;

    public SecurityConfig(CustomUserDetailsService userDetailsService, AuditoriaLogin auditoriaLogin) {
        this.userDetailsService = userDetailsService;
        this.auditoriaLogin = auditoriaLogin;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/login", "/acceso-denegado").permitAll()
                        .requestMatchers("/usuarios/**").hasRole("ADMINISTRADOR")
                        .requestMatchers("/clientes/nuevo", "/clientes/editar/**", "/clientes/eliminar/**")
                        .hasAuthority("CLIENTES_EDITAR")
                        .requestMatchers(HttpMethod.POST, "/clientes")
                        .hasAuthority("CLIENTES_EDITAR")
                        .requestMatchers("/clientes/**")
                        .hasAuthority("CLIENTES_VER")
                        .requestMatchers("/pedidos/nuevo", "/pedidos/*/editar", "/pedidos/*/eliminar")
                        .hasAuthority("PEDIDOS_EDITAR")
                        .requestMatchers(HttpMethod.POST, "/pedidos/guardar")
                        .hasAuthority("PEDIDOS_EDITAR")
                        .requestMatchers("/pedidos/**")
                        .hasAuthority("PEDIDOS_VER")
                        .requestMatchers("/productos/**")
                        .hasAuthority("PRODUCTOS_VER")
                        .requestMatchers("/facturas/**")
                        .hasAuthority("FACTURA_VER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/inicio", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/acceso-denegado")
                );

        return http.build();
    }
}