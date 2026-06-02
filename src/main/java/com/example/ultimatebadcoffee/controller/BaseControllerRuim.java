package com.example.ultimatebadcoffee.controller;

import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

// gambiarra - base controller ruim
public class BaseControllerRuim {

    protected ResponseEntity<Object> fazCoisa(Object body) {
        System.out.println("=== BaseControllerRuim.fazCoisa ===");
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", "ok");
        resposta.put("data", body);
        resposta.put("mensagem", "processado com sucesso (base controller ruim)");
        return ResponseEntity.ok(resposta);
    }

    protected ResponseEntity<Object> fazCoisa(Object body, String mensagemExtra) {
        System.out.println("=== BaseControllerRuim.fazCoisa com extra ===");
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", "ok");
        resposta.put("data", body);
        resposta.put("mensagem", mensagemExtra);
        return ResponseEntity.ok(resposta);
    }

    protected ResponseEntity<Object> erroGenerico(String mensagem) {
        System.out.println("=== BaseControllerRuim.erroGenerico ===");
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", "erro");
        resposta.put("mensagem", mensagem);
        return ResponseEntity.ok(resposta);
    }

    protected ResponseEntity<Object> xpto(Object obj) {
        System.out.println("=== xpto ===");
        return ResponseEntity.ok(obj);
    }
}
