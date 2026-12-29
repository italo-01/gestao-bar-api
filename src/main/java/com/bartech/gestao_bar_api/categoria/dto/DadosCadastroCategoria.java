package com.bartech.gestao_bar_api.categoria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosCadastroCategoria (
    @NotBlank(message = "O nome é obrigatorio")
    @Size(max = 60, message = "O nome deve ter no máximo 60 caracteres")
    String nome

) {
}