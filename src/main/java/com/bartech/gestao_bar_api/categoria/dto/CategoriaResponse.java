package com.bartech.gestao_bar_api.categoria.dto;

import com.bartech.gestao_bar_api.categoria.domain.Categoria;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public record CategoriaResponse(Long id, String nome, Instant criadoEm){

    public static CategoriaResponse de(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getCriadoEm());

    }
}