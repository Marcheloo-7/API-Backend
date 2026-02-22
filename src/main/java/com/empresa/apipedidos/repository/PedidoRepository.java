package com.empresa.apipedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.empresa.apipedidos.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
}
