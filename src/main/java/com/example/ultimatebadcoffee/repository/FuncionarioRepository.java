package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
