package com.empresa.apipedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.empresa.apipedidos.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}
