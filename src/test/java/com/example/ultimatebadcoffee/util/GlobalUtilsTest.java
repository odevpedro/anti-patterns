package com.example.ultimatebadcoffee.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalUtilsTest {
    @Test
    void multiplicaPrecoPelaQuantidade() {
        assertEquals(22.5, GlobalUtils.calculaPreco(7.5, 3), 0.001);
        assertEquals(0.0, GlobalUtils.calculaPreco(7.5, 0), 0.001);
    }

    @Test
    void aplicaAcrescimoUmaVezPorPedido() {
        assertEquals(24.5, GlobalUtils.calculaPreco(7.5, 3, 2.0), 0.001);
    }
}
