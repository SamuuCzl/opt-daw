package com.jpa.jpa.services;

import com.jpa.jpa.models.usuario;
import com.jpa.jpa.repositories.usuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class usuarioService {

    @Autowired
    private usuarioRepository usuarioRepository;

    public List<usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public usuario guardar(usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}
