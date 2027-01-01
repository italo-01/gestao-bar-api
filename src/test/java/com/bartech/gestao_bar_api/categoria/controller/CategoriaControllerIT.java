package com.bartech.gestao_bar_api.categoria.controller;

import com.bartech.gestao_bar_api.categoria.domain.Categoria;
import com.bartech.gestao_bar_api.categoria.repository.CategoriaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class CategoriaControllerIT {
    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17-alpine");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @BeforeEach
    void limparBaseDeDados() {
        categoriaRepository.deleteAll();
    }

    @Test
    void deveCadstrarCategoriaERetornar201ComLocation() throws Exception{
        String json = """
        {"nome": "Bebidas"}
        """;

        mockMvc.perform(post("/api/v1/categorias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Bebidas"));

    }
    @Test
    void deveRetornar400QuandoNomeForVazio() throws Exception {
        String json = """
                {"nome": " "}
                """;

        mockMvc.perform(post("/api/v1/categorias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Dados inválidos"))
                .andExpect(jsonPath("$.campos[0].campo").value("nome"))
                .andExpect(jsonPath("$.campos[0].mensagem").value("O nome é obrigatorio"));

        assertEquals(0, categoriaRepository.count());
    }
    @Test
    void deveRetornar409QuandoNomeForDuplicado() throws Exception{

        categoriaRepository.save(new Categoria("Bebidas"));

        String json = """
        {"nome": "Bebidas"}
        """;
        mockMvc.perform(post("/api/v1/categorias")

                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isConflict());

        assertEquals(1, categoriaRepository.count());

    }
    @Test
    void deveRetornar409QuandoNomeDuplicadoComMaiusculaDiferente() throws Exception{

        categoriaRepository.save(new Categoria("Bebidas"));

        String json = """
        {"nome": "bebidas"}
        """;

        mockMvc.perform(post("/api/v1/categorias")
                 .contentType(MediaType.APPLICATION_JSON)
                 .content(json))
                 .andExpect(status().isConflict());

        assertEquals(1, categoriaRepository.count());

    }
    @Test
    void deveRetornar400QuandoNomeMaiorQue60Caracteres() throws Exception {

        String nome = "A".repeat(61);

        String json = """
        {"nome": "%s"}
        """.formatted(nome);

        mockMvc.perform(post("/api/v1/categorias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Dados inválidos"))
                .andExpect(jsonPath("$.campos[0].campo").value("nome"))
                .andExpect(jsonPath("$.campos[0].mensagem").value("O nome deve ter no máximo 60 caracteres"));

        assertEquals(0, categoriaRepository.count());


    }
    @Test
    void deveRetornar201ComNomeSemEspaço () throws Exception{

        String json = """
        {"nome": " Bebidas  "}
        """;

        mockMvc.perform(post("/api/v1/categorias")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Bebidas"));

        assertEquals(1, categoriaRepository.count());

    }
            
}
