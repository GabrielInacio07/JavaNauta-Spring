package com.javanauta.springJavaNauta.Insfrastructure.repository;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository <Usuario, Long> {

    boolean existsByEmail(String email);
}
