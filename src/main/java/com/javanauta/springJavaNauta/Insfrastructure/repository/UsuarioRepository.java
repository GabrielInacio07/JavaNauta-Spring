package com.javanauta.springJavaNauta.Insfrastructure.repository;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);
    Optional <Usuario> findByEmail(String email);
}
