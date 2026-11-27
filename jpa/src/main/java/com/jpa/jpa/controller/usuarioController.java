package com.jpa.jpa.controller;

import com.jpa.jpa.models.usuario;
import com.jpa.jpa.services.usuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class usuarioController {

    @Autowired
    private usuarioService usuarioService;

    @GetMapping
    public List<usuario> obtenerTodos() {
        return usuarioService.listarTodos();
    }

    @PostMapping
    public usuario guardarUsuario(@RequestBody usuario usuario) {
        return usuarioService.guardar(usuario);
    }
}
