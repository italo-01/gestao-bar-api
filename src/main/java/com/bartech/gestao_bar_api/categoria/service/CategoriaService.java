package com.bartech.gestao_bar_api.categoria.service;

import com.bartech.gestao_bar_api.categoria.domain.Categoria;
import com.bartech.gestao_bar_api.categoria.dto.CategoriaResponse;
import com.bartech.gestao_bar_api.categoria.dto.DadosCadastroCategoria;
import com.bartech.gestao_bar_api.categoria.dto.DadosListagemCategoria;
import com.bartech.gestao_bar_api.categoria.repository.CategoriaRepository;
import com.bartech.gestao_bar_api.compartilhado.exception.ConflitoException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public CategoriaResponse cadastrarCategoria(DadosCadastroCategoria dados){

         String nome = dados.nome().trim();

        if (categoriaRepository.existsByNomeIgnoreCase(nome)) {
            throw new ConflitoException("Ja existe uma categoria com o nome informado: " + nome);
        }

        Categoria categoria =  categoriaRepository.save(new Categoria(nome));
        return CategoriaResponse.de(categoria);

    }
    @Transactional(readOnly = true)
    public List<DadosListagemCategoria> listarCategoria(){

        var lista = categoriaRepository.findAllByOrderByNomeAsc();

        return lista
                .stream()
                .map(DadosListagemCategoria::de)
                .toList();

    }
}
