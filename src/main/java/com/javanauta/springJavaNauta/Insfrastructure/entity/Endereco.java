package com.javanauta.springJavaNauta.Insfrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table
public class Endereco {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String rua;

    @Column(nullable = false, length = 16)
    private String cep;

    @Column(nullable = false, length = 16)
    private String bairro;

    @Column (nullable = false, length = 30)
    private String cidade;

    @Column (nullable = false, length = 2)
    private String estado;

    @Column (nullable = false)
    private String complemento;


}