package com.bartech.gestao_bar_api.categoria.dto;

import com.bartech.gestao_bar_api.categoria.domain.Categoria;

public record DadosListagemCategoria(Long id, String nome) {
    public static DadosListagemCategoria de (Categoria categoria){
        return new DadosListagemCategoria(
                categoria.getId(),
                categoria.getNome()
        );
    }
}
