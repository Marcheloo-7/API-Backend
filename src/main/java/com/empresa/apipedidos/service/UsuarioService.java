package com.empresa.apipedidos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.empresa.apipedidos.model.Usuario;
import com.empresa.apipedidos.repository.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository repo;

    public Usuario registrar(String user, String pass) {
        Usuario u = new Usuario();
        u.setUsername(user);
        u.setPassword(pass);
        return repo.save(u);
    }
}
