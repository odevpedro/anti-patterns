package com.example.ultimatebadcoffee.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "avaliacao_pedido")
public class AvaliacaoPedido extends BaseEntity {

    private Integer nota;

    @Column(length = 500)
    private String comentario;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pedido_id")
    @JsonIgnore
    private Pedido pedido;

    @OneToMany(mappedBy = "avaliacao", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<ComentarioAvaliacao> comentarios = new ArrayList<>();

    public AvaliacaoPedido() {
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<ComentarioAvaliacao> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<ComentarioAvaliacao> comentarios) {
        this.comentarios = comentarios;
    }
}
