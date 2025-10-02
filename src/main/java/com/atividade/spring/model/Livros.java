package com.atividade.spring.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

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

    @Column(name = "titulo", length = 255, nullable = false)
    private String titulo;

    @Column(name = "autor", length = 255, nullable = false)
    private String autor;

    @Column(name = "codigo_isbn", length = 255, nullable = false)
    private String codigoIsbn;

    @Column(name = "preco", nullable = false)
    private BigDecimal preco;

    @Column(name = "ano_publicacao", nullable = false)
    private LocalDate anoPublicacao;

    public Livros(String titulo, String autor, String codigoIsbn, BigDecimal preco, LocalDate anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigoIsbn = codigoIsbn;
        this.preco = preco;
        this.anoPublicacao = anoPublicacao;
    }
}
