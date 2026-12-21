package com.javanauta.springJavaNauta.controller;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Usuario;
import com.javanauta.springJavaNauta.business.UsuarioService;
import com.javanauta.springJavaNauta.controller.dto.UsuarioDTO;
import com.javanauta.springJavaNauta.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        service.salvaUsuario(usuario);

        return ResponseEntity.status(201).build();
    }

    @PostMapping("/login")
    public String login (@RequestBody UsuarioDTO dto){

        Authentication authentication = authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha()));

        return  jwtUtil.generateToken(authentication.getName());
    }

}
