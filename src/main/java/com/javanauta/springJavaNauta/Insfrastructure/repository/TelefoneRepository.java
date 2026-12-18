package com.javanauta.springJavaNauta.Insfrastructure.repository;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelefoneRepository extends JpaRepository <Telefone, Long> {
}
