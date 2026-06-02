package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.DocumentoCliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentoClienteRepository extends JpaRepository<DocumentoCliente, Long> {
}
