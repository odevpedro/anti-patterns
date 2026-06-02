package com.example.ultimatebadcoffee.entity;

import com.example.ultimatebadcoffee.enums.CargoFuncionario;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "funcionario")
public class Funcionario extends BaseEntity {

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cpf;

    @Enumerated(EnumType.STRING)
    private CargoFuncionario cargo;

    private Double salario;

    private String email;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "unidade_id")
    @JsonIgnore
    private UnidadeCafeteria unidade;

    public Funcionario() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public CargoFuncionario getCargo() {
        return cargo;
    }

    public void setCargo(CargoFuncionario cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @JsonIgnore
    public UnidadeCafeteria getUnidade() {
        return unidade;
    }

    public void setUnidade(UnidadeCafeteria unidade) {
        this.unidade = unidade;
    }
}
