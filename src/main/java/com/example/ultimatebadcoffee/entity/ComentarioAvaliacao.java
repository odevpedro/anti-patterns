package com.example.ultimatebadcoffee.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "comentario_avaliacao")
public class ComentarioAvaliacao extends BaseEntity {

    private String texto;

    private String autor;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "avaliacao_id")
    @JsonIgnore
    private AvaliacaoPedido avaliacao;

    public ComentarioAvaliacao() {
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @JsonIgnore
    public AvaliacaoPedido getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(AvaliacaoPedido avaliacao) {
        this.avaliacao = avaliacao;
    }
}
