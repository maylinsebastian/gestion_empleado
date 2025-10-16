package com.proyecto.gestion_empleado.Config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;



@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 🔒 Desactiva CSRF para permitir peticiones POST desde el frontend
            .csrf(csrf -> csrf.disable())

            // 🔓 Permite acceso a tus páginas y APIs sin autenticación
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/",                      // raíz
                    "/inicio.html",           // bienvenida
                    "/index.html",            // login
                    "/empleados.html",        // panel principal
                    "/css/**", "/js/**", "/images/**", // recursos estáticos
                    "/static/**",             // ⚡ agregado: acceso a archivos dentro de /static
                    "/api/register",
                    "/api/login",
                    "/api/empleados/**"
                ).permitAll()  // Permite acceso libre a estas rutas

                // 🔒 Cualquier otra ruta necesita autenticación
                .anyRequest().authenticated()
            )

            // 🚫 Desactiva el formulario de login y autenticación básica
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable());

        return http.build();
    }

    // 🔐 Cifra las contraseñas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}