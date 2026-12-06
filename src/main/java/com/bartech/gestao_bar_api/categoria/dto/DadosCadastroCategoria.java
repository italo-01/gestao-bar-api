package com.bartech.gestao_bar_api.categoria.dto;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroCategoria (
    @NotBlank
    String nome

) {
}