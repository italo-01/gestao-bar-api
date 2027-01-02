package com.bartech.gestao_bar_api.categoria.repository;

import com.bartech.gestao_bar_api.categoria.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
        boolean existsByNomeIgnoreCase(String nome);
        List<Categoria> findAllByOrderByNomeAsc();
}
