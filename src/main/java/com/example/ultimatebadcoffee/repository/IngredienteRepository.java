package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {
}
