package com.javanauta.springJavaNauta.Insfrastructure.repository;

import com.javanauta.springJavaNauta.Insfrastructure.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository <Endereco, Long> {
}
