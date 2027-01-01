package com.bartech.gestao_bar_api.categoria.controller;

import com.bartech.gestao_bar_api.categoria.dto.DadosCadastroCategoria;
import com.bartech.gestao_bar_api.categoria.dto.CategoriaResponse;
import com.bartech.gestao_bar_api.categoria.dto.DadosListagemCategoria;
import com.bartech.gestao_bar_api.categoria.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> cadastrar(@RequestBody @Valid DadosCadastroCategoria dados,
            UriComponentsBuilder uribuilder) {

        CategoriaResponse resposta = categoriaService.cadastrarCategoria(dados);

        URI uri = uribuilder.path("/api/v1/categorias/{id}").buildAndExpand(resposta.id()).toUri();

        return ResponseEntity.created(uri).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemCategoria>>listar(){

        var lista = categoriaService.listarCategoria();

        return ResponseEntity.ok(lista);
    }
}
