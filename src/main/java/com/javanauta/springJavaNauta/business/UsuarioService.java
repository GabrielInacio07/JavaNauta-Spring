package com.javanauta.springJavaNauta.business;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Usuario;
import com.javanauta.springJavaNauta.Insfrastructure.exception.ConflictException;
import com.javanauta.springJavaNauta.Insfrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService{

    private final UsuarioRepository usuarioRepository;

    public Usuario salvaUsuario (Usuario usuario) {

        try {
            if (!verificaEmailExits(usuario.getEmail())) {

                return usuarioRepository.save(usuario);
            }
        } catch (ConflictException e) {
            throw new ConflictException("Email já existe: " + e);
        }

        return usuario;
    }

    public boolean verificaEmailExits (String email){
        return usuarioRepository.existsByEmail(email);
    }
}
