package com.proyecto.gestion_empleado.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.proyecto.gestion_empleado.Entity.Usuario;
import com.proyecto.gestion_empleado.Service.UsuarioService;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UsuarioService usuarioService;
   
    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
     
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
        try {
            Usuario usuarioRegistrado = usuarioService.registrarUsuario(usuario);
            return ResponseEntity.ok(usuarioRegistrado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> login() {
        
        return ResponseEntity.ok("Login exitoso");
    }
}