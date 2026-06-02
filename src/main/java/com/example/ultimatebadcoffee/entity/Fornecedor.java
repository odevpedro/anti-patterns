package com.example.ultimatebadcoffee.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fornecedor")
public class Fornecedor extends BaseEntity {

    @Column(nullable = false)
    private String nome;

    private String cnpj;

    private String email;

    private String telefone;

    private String endereco;

    @OneToMany(mappedBy = "fornecedor", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<LoteProduto> lotes = new ArrayList<>();

    @OneToMany(mappedBy = "fornecedor", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Produto> produtos = new ArrayList<>();

    public Fornecedor() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @JsonIgnore
    public List<LoteProduto> getLotes() {
        return lotes;
    }

    public void setLotes(List<LoteProduto> lotes) {
        this.lotes = lotes;
    }

    @JsonIgnore
    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
}
