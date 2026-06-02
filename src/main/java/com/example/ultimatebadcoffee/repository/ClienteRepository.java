package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    @Query("select c from Cliente c where c.nome like '%' || ?1 || '%'")
    java.util.List<Cliente> buscaPorNomeLike(String nome);

    @Query("select c from Cliente c where c.email = ?1")
    Cliente buscaPorEmail(String email);
}
