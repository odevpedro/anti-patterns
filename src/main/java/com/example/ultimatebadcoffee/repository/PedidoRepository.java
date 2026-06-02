package com.example.ultimatebadcoffee.repository;

import com.example.ultimatebadcoffee.entity.Pedido;
import com.example.ultimatebadcoffee.enums.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @Query("select p from Pedido p where p.cliente.id = ?1")
    List<Pedido> buscaPorCliente(Long clienteId);

    @Query("select p from Pedido p where p.status = ?1")
    List<Pedido> buscaPorStatus(StatusPedido status);
}
