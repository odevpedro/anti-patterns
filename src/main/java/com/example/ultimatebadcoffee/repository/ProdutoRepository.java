package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    @Query("select p from Produto p where p.nome like '%' || ?1 || '%'")
    List<Produto> buscaPorNome(String nome);

    @Query("select p from Produto p where p.categoria.id = ?1")
    List<Produto> buscaPorCategoria(Long categoriaId);
}
