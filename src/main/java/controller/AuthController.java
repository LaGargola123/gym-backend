package com.soft.gymbackend.controller;

import com.soft.gymbackend.model.Usuario;
import com.soft.gymbackend.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioRepository usuarioRepository;

    public AuthController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        Optional<Usuario> usuario = usuarioRepository.findByUsername(username);

        if (usuario.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("error", "Usuario no encontrado"));
        }

        if (!usuario.get().getPasswordHash().equals(password)) {
            return ResponseEntity.status(401).body(Map.of("error", "Contraseña incorrecta"));
        }

        return ResponseEntity.ok(Map.of(
                "id",       usuario.get().getId(),
                "nombre",   usuario.get().getNombre(),
                "apellido", usuario.get().getApellido(),
                "username", usuario.get().getUsername(),
                "rol",      usuario.get().getRol()
        ));
    }
}