package com.javanauta.springJavaNauta.controller;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Usuario;
import com.javanauta.springJavaNauta.business.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario (@RequestBody Usuario usuario){
        service.salvaUsuario(usuario);

        return ResponseEntity.status(201).build();
    }
}
