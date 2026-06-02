package com.example.ultimatebadcoffee.entity;

import com.example.ultimatebadcoffee.enums.TipoEventoSistema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "evento_sistema")
public class EventoSistema extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private TipoEventoSistema tipo;

    @Column(nullable = false)
    private String descricao;

    @Column(length = 1000)
    private String dados;

    public EventoSistema() {
    }

    public TipoEventoSistema getTipo() {
        return tipo;
    }

    public void setTipo(TipoEventoSistema tipo) {
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDados() {
        return dados;
    }

    public void setDados(String dados) {
        this.dados = dados;
    }
}
