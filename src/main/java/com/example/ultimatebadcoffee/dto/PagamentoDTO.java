package com.example.ultimatebadcoffee.dto;

import com.example.ultimatebadcoffee.enums.FormaPagamento;

public class PagamentoDTO {

    private Long id;
    private FormaPagamento formaPagamento;
    private String numeroCartaoFake;
    private String cvvFake;
    private Integer parcelas;
    private Long pedidoId;

    public PagamentoDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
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

    public Integer getParcelas() {
        return parcelas;
    }

    public void setParcelas(Integer parcelas) {
        this.parcelas = parcelas;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }
}
