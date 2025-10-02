package com.atividade.spring.controller.DTOs;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateLivrosDTO(String titulo, String autor, String codigoIsbn, BigDecimal preco, LocalDate anoPublicacao) {
}
