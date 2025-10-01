package com.atividade.spring.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Livros")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Livros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String titulo;

    @Column
    private String autor;

    @Column
    private String codigoIsbn;

    @Column
    private BigDecimal preco;

    @Column
    private LocalDate anoPublicacao;
}
