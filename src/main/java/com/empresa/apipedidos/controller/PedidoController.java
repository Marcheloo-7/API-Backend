package com.empresa.apipedidos.controller;

import com.empresa.apipedidos.model.Pedido;
import com.empresa.apipedidos.repository.PedidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoRepository repo;

    public PedidoController(PedidoRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/sync")
    public ResponseEntity<Map<String, Object>> sync(@RequestBody Pedido pedido) {

        Map<String, Object> response = new HashMap<>();

        try {
            // 🔎 Validaciones mínimas
            if (pedido.getCliente() == null || pedido.getCliente().isBlank()) {
                response.put("status", "ERROR");
                response.put("message", "El nombre del cliente es obligatorio");
                return ResponseEntity.badRequest().body(response);
            }

            if (pedido.getTelefono() == null || pedido.getTelefono().isBlank()) {
                response.put("status", "ERROR");
                response.put("message", "El teléfono del cliente es obligatorio");
                return ResponseEntity.badRequest().body(response);
            }

            if (pedido.getLatitud() == 0 || pedido.getLongitud() == 0) {
                response.put("status", "ERROR");
                response.put("message", "La ubicación GPS es obligatoria");
                return ResponseEntity.badRequest().body(response);
            }

            // 🕒 Datos controlados por el servidor
            pedido.setFecha(LocalDateTime.now().toString());
            pedido.setEstado("SINCRONIZADO");

            repo.save(pedido);

            // ✅ Respuesta estructurada
            response.put("status", "OK");
            response.put("message", "Pedido sincronizado correctamente");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "ERROR");
            response.put("message", "Error interno al sincronizar el pedido");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(repo.findAll());
    }
}
