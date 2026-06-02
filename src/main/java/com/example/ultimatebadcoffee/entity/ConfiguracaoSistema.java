package com.example.ultimatebadcoffee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "configuracao_sistema")
public class ConfiguracaoSistema extends BaseEntity {

    @Column(nullable = false)
    private String chave;

    private String valor;

    private String descricao;

    public ConfiguracaoSistema() {
    }

    public String getChave() {
        return chave;
    }

    public void setChave(String chave) {
        this.chave = chave;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
