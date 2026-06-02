package com.example.ultimatebadcoffee.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

// gambiarra
public class GlobalUtils {

    private static final Random RANDOM = new Random();

    public static Double calculaPreco(Double precoBase, Integer quantidade) {
        System.out.println("=== calculaPreco ===");
        System.out.println("Preco base: " + precoBase);
        System.out.println("Quantidade: " + quantidade);
        Double resultado = precoBase * quantidade;
        System.out.println("Resultado: " + resultado);
        return resultado;
    }

    public static Double calculaPreco(Double precoBase, Integer quantidade, Double acrescimo) {
        System.out.println("=== calculaPreco com acrescimo ===");
        Double base = precoBase * quantidade;
        Double resultado = base + acrescimo;
        System.out.println("Resultado: " + resultado);
        return resultado;
    }

    public static Double calculaDesconto(Double valorTotal, Double percentual) {
        System.out.println("=== calculaDesconto ===");
        System.out.println("Valor total: " + valorTotal);
        System.out.println("Percentual: " + percentual);
        Double resultado = valorTotal * (percentual / 100.0);
        System.out.println("Valor desconto: " + resultado);
        return resultado;
    }

    public static Double calculaTaxa(Double valorTotal, Double percentualTaxa) {
        System.out.println("=== calculaTaxa ===");
        System.out.println("Valor total: " + valorTotal);
        System.out.println("Percentual taxa: " + percentualTaxa);
        Double resultado = valorTotal * (percentualTaxa / 100.0);
        System.out.println("Valor taxa: " + resultado);
        return resultado;
    }

    public static Boolean validaCpfFalso(String cpf) {
        System.out.println("=== validaCpfFalso ===");
        System.out.println("Validando CPF: " + cpf);
        if (cpf == null) {
            System.out.println("CPF nulo, retornando false");
            return false;
        }
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        System.out.println("CPF limpo: " + cpfLimpo);
        if (cpfLimpo.length() != 11) {
            System.out.println("CPF com " + cpfLimpo.length() + " digitos, retornando false");
            return false;
        }
        System.out.println("CPF valido (validacao fake)");
        return true;
    }

    public static Boolean validaCartaoFake(String numeroCartao, String cvv) {
        System.out.println("=== validaCartaoFake ===");
        System.out.println("Numero cartao: " + numeroCartao);
        System.out.println("CVV: " + cvv);
        if (numeroCartao == null || cvv == null) {
            System.out.println("Cartao ou CVV nulo");
            return false;
        }
        String cartaoLimpo = numeroCartao.replaceAll("[^0-9]", "");
        if (cartaoLimpo.length() < 13 || cartaoLimpo.length() > 19) {
            System.out.println("Tamanho cartao invalido: " + cartaoLimpo.length());
            return false;
        }
        if (cvv.length() < 3 || cvv.length() > 4) {
            System.out.println("CVV invalido: " + cvv.length());
            return false;
        }
        System.out.println("Cartao valido (validacao fake)");
        return true;
    }

    public static String montaEmailFake(String nomeCliente, String assunto) {
        System.out.println("=== montaEmailFake ===");
        String email = "Olá " + nomeCliente + ",\n\n" +
                "Segue atualizacao sobre: " + assunto + "\n\n" +
                "Atenciosamente,\nBad Coffee API (sistema fake)";
        System.out.println("Email montado para: " + nomeCliente);
        return email;
    }

    public static String converteTexto(String texto) {
        System.out.println("=== converteTexto ===");
        String convertido = texto != null ? texto.toUpperCase().trim() : "";
        System.out.println("Texto convertido: " + convertido);
        return convertido;
    }

    public static String geraProtocolo() {
        String protocolo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        System.out.println("=== geraProtocolo ===");
        System.out.println("Protocolo gerado: " + protocolo);
        return protocolo;
    }

    public static String geraSenhaFake() {
        String senha = "SENHA_" + RANDOM.nextInt(99999);
        System.out.println("=== geraSenhaFake ===");
        System.out.println("Senha gerada: " + senha);
        return senha;
    }

    public static String simulaCriptografiaInsegura(String texto) {
        System.out.println("=== simulaCriptografiaInsegura ===");
        StringBuilder criptografado = new StringBuilder();
        for (char c : texto.toCharArray()) {
            criptografado.append((char) (c + 1));
        }
        String resultado = criptografado.toString();
        System.out.println("Texto original: " + texto);
        System.out.println("Texto criptografado: " + resultado);
        return resultado;
    }

    public static String parsingManualSimples(String texto, String separador, int indice) {
        System.out.println("=== parsingManualSimples ===");
        if (texto == null || texto.isEmpty()) {
            System.out.println("Texto vazio");
            return "";
        }
        String[] partes = texto.split(separador);
        String resultado = indice < partes.length ? partes[indice] : "";
        System.out.println("Parsing de: " + texto);
        System.out.println("Resultado indice " + indice + ": " + resultado);
        return resultado;
    }

    public static String formataData(Date data) {
        if (data == null) return "";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return sdf.format(data);
    }

    public static void logInfo(String mensagem) {
        System.out.println("[INFO] " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + " - " + mensagem);
    }

    public static void logErro(String mensagem) {
        System.out.println("[ERRO] " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + " - " + mensagem);
    }

    public static void logSensivel(String label, String valor) {
        System.out.println("[DADO SENSIVEL] " + label + " = " + valor);
    }
}
