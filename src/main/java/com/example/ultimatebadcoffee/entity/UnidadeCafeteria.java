package com.example.ultimatebadcoffee.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "unidade_cafeteria")
public class UnidadeCafeteria extends BaseEntity {

    @Column(nullable = false)
    private String nome;

    private String endereco;

    private String telefone;

    private String horarioFuncionamento;

    @OneToMany(mappedBy = "unidade", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Funcionario> funcionarios = new ArrayList<>();

    @OneToMany(mappedBy = "unidade", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Mesa> mesas = new ArrayList<>();

    @OneToMany(mappedBy = "unidade", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<FilaEspera> filasEspera = new ArrayList<>();

    @OneToMany(mappedBy = "unidade", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Estoque> estoques = new ArrayList<>();

    public UnidadeCafeteria() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getHorarioFuncionamento() {
        return horarioFuncionamento;
    }

    public void setHorarioFuncionamento(String horarioFuncionamento) {
        this.horarioFuncionamento = horarioFuncionamento;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public List<Mesa> getMesas() {
        return mesas;
    }

    public void setMesas(List<Mesa> mesas) {
        this.mesas = mesas;
    }

    public List<FilaEspera> getFilasEspera() {
        return filasEspera;
    }

    public void setFilasEspera(List<FilaEspera> filasEspera) {
        this.filasEspera = filasEspera;
    }

    public List<Estoque> getEstoques() {
        return estoques;
    }

    public void setEstoques(List<Estoque> estoques) {
        this.estoques = estoques;
    }
}
