package com.drakkar.controller;

import com.drakkar.entity.Usuario;
import com.drakkar.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> registrar(@RequestBody Usuario usuario) {
        Usuario nuevoUsuario = usuarioService.registrarUsuario(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }

    @GetMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username) {
        Usuario usuario = usuarioService.buscarPorUsername(username);
        if (usuario != null) {
            return ResponseEntity.ok("Usuario encontrado");
        } else {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }
}
