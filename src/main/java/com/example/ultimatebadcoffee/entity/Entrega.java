package com.example.ultimatebadcoffee.entity;

import com.example.ultimatebadcoffee.enums.StatusEntrega;
import com.example.ultimatebadcoffee.enums.TipoEntrega;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "entrega")
public class Entrega extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private TipoEntrega tipo;

    @Enumerated(EnumType.STRING)
    private StatusEntrega status;

    private String enderecoEntrega;

    private Date dataSaida;

    private Date dataPrevisao;

    private Date dataEntrega;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pedido_id")
    @JsonIgnore
    private Pedido pedido;

    @OneToOne(mappedBy = "entrega", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private RastreioEntrega rastreio;

    public Entrega() {
    }

    public TipoEntrega getTipo() {
        return tipo;
    }

    public void setTipo(TipoEntrega tipo) {
        this.tipo = tipo;
    }

    public StatusEntrega getStatus() {
        return status;
    }

    public void setStatus(StatusEntrega status) {
        this.status = status;
    }

    public String getEnderecoEntrega() {
        return enderecoEntrega;
    }

    public void setEnderecoEntrega(String enderecoEntrega) {
        this.enderecoEntrega = enderecoEntrega;
    }

    public Date getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(Date dataSaida) {
        this.dataSaida = dataSaida;
    }

    public Date getDataPrevisao() {
        return dataPrevisao;
    }

    public void setDataPrevisao(Date dataPrevisao) {
        this.dataPrevisao = dataPrevisao;
    }

    public Date getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(Date dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    @JsonIgnore
    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public RastreioEntrega getRastreio() {
        return rastreio;
    }

    public void setRastreio(RastreioEntrega rastreio) {
        this.rastreio = rastreio;
    }
}
