package com.empresa.apipedidos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.empresa.apipedidos.dto.LoginRequest;
import com.empresa.apipedidos.model.Usuario;
import com.empresa.apipedidos.repository.UsuarioRepository;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository repo;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {

        String username = body.get("username");
        String password = body.get("password");

        if (repo.findByUsername(username).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Usuario ya existe"));
        }

        Usuario u = new Usuario();
        u.setUsername(username);
        u.setPassword(password);

        repo.save(u);

        return ResponseEntity.ok(
                Map.of("message", "Usuario registrado correctamente")
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        Usuario u = repo.findByUsername(req.getUsername()).orElse(null);

        if (u == null) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Usuario no existe"));
        }

        if (!u.getPassword().equals(req.getPassword())) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Contraseña incorrecta"));
        }

        String token = u.getUsername();

        return ResponseEntity.ok(
                Map.of("token", token)
        );
    }
}
