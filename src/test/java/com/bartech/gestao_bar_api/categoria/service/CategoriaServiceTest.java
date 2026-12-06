package com.bartech.gestao_bar_api.categoria.service;

import com.bartech.gestao_bar_api.categoria.domain.Categoria;
import com.bartech.gestao_bar_api.categoria.dto.CategoriaResponse;
import com.bartech.gestao_bar_api.categoria.dto.DadosCadastroCategoria;
import com.bartech.gestao_bar_api.categoria.repository.CategoriaRepository;
import com.bartech.gestao_bar_api.compartilhado.exception.ConflitoException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

public class CategoriaServiceTest {
    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    @Test
    void deveSalvarCategoria() {

        DadosCadastroCategoria dados = new DadosCadastroCategoria("Bebidas");

        when(categoriaRepository.existsByNomeIgnoreCase(dados.nome())).thenReturn(false);
        when (categoriaRepository.save(any(Categoria.class))).
                thenAnswer(invocation -> invocation.getArgument(0));

        CategoriaResponse response = categoriaService.cadastrarCategoria(dados);

        assertEquals("Bebidas", response.nome());

    }
    @Test
    void deveLancarConflitoQuandoNomeJaExiste(){

        DadosCadastroCategoria dados = new DadosCadastroCategoria("Bebidas");

        when(categoriaRepository.existsByNomeIgnoreCase(dados.nome())).thenReturn(true);

        assertThrows(ConflitoException.class, () -> categoriaService.cadastrarCategoria(dados));

        verify(categoriaRepository, never()).save(any(Categoria.class));
    }

    @Test
    void deveRemoverEspacosEmBrancoDoNome(){

        DadosCadastroCategoria dados = new DadosCadastroCategoria(" Bebidas ");

        when(categoriaRepository.existsByNomeIgnoreCase("Bebidas")).thenReturn(false);
        when(categoriaRepository.save(any(Categoria.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        categoriaService.cadastrarCategoria(dados);

        ArgumentCaptor<Categoria> captor = ArgumentCaptor.forClass(Categoria.class);
        verify(categoriaRepository).save(captor.capture());
        assertEquals("Bebidas", captor.getValue().getNome());

    }
}
