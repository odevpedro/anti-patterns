package com.example.ultimatebadcoffee.entity;

import com.example.ultimatebadcoffee.enums.FormaPagamento;
import com.example.ultimatebadcoffee.enums.StatusPagamento;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pagamento")
public class Pagamento extends BaseEntity {

    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;

    @Enumerated(EnumType.STRING)
    private StatusPagamento status;

    private Double valorTotal;

    private Double valorPago;

    private Double troco;

    private Integer parcelas;

    private String numeroCartaoFake;

    private String cvvFake;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pedido_id")
    @JsonIgnore
    private Pedido pedido;

    @OneToMany(mappedBy = "pagamento", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<ParcelaPagamento> parcelasList = new ArrayList<>();

    @OneToMany(mappedBy = "pagamento", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<TransacaoPagamento> transacoes = new ArrayList<>();

    public Pagamento() {
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public StatusPagamento getStatus() {
        return status;
    }

    public void setStatus(StatusPagamento status) {
        this.status = status;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Double getValorPago() {
        return valorPago;
    }

    public void setValorPago(Double valorPago) {
        this.valorPago = valorPago;
    }

    public Double getTroco() {
        return troco;
    }

    public void setTroco(Double troco) {
        this.troco = troco;
    }

    public Integer getParcelas() {
        return parcelas;
    }

    public void setParcelas(Integer parcelas) {
        this.parcelas = parcelas;
    }

    public String getNumeroCartaoFake() {
        return numeroCartaoFake;
    }

    public void setNumeroCartaoFake(String numeroCartaoFake) {
        this.numeroCartaoFake = numeroCartaoFake;
    }

    public String getCvvFake() {
        return cvvFake;
    }

    public void setCvvFake(String cvvFake) {
        this.cvvFake = cvvFake;
    }

    @JsonIgnore
    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<ParcelaPagamento> getParcelasList() {
        return parcelasList;
    }

    public void setParcelasList(List<ParcelaPagamento> parcelasList) {
        this.parcelasList = parcelasList;
    }

    public List<TransacaoPagamento> getTransacoes() {
        return transacoes;
    }

    public void setTransacoes(List<TransacaoPagamento> transacoes) {
        this.transacoes = transacoes;
    }
}
