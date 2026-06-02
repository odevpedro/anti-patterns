package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

    @Query("select e from Estoque e where e.quantidadeAtual < e.quantidadeMinima")
    List<Estoque> buscaEstoqueAbaixoDoMinimo();
}
