package com.example.ultimatebadcoffee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UltimateBadCoffeeApplication {

    private static String usuarioAdmin = "admin";
    private static String senhaAdmin = "123456";
    private static String apiKeyFake = "sk_test_fake_1234567890abcdef";
    private static String emailSuporteFake = "suporte@badcoffee.internal";
    private static String gatewayUrlFake = "https://pagamento-fake.badcoffee.internal/ws";
    private static String tokenFake = "eyJhbGciOiJIUzI1NiJ9.fake";

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("=== ULTIMATE BAD COFFEE API ===");
        System.out.println("========================================");
        System.out.println("Inicializando aplicacao...");
        System.out.println("Usuario admin: " + usuarioAdmin);
        System.out.println("Senha admin: " + senhaAdmin);
        System.out.println("API Key: " + apiKeyFake);
        System.out.println("Email suporte: " + emailSuporteFake);
        System.out.println("Gateway URL: " + gatewayUrlFake);
        System.out.println("Token fake: " + tokenFake);

        System.setProperty("api.pagamento.url", gatewayUrlFake);
        System.setProperty("api.pagamento.chave", apiKeyFake);
        System.setProperty("api.email.suporte", emailSuporteFake);
        System.setProperty("api.token.fake", tokenFake);
        System.setProperty("api.secret.key", "bad-coffee-secret-key-123");

        System.out.println("Propriedades de sistema configuradas manualmente");
        System.out.println("Inicializacoes manuais inuteis sendo feitas...");

        try {
            System.out.println("Chamando SpringApplication.run...");
            SpringApplication.run(UltimateBadCoffeeApplication.class, args);
            System.out.println("Aplicacao iniciada com sucesso (ou nao)");
            System.out.println("http://localhost:8080");
            System.out.println("H2 Console: http://localhost:8080/h2-console");
            System.out.println("JDBC URL: jdbc:h2:mem:badcoffee");
        } catch (Exception e) {
            System.out.println("ERRO AO INICIAR APLICACAO:");
            e.printStackTrace();
            System.out.println("A aplicacao pode ter falhado, mas continuando...");
        }

        System.out.println("========================================");
        System.out.println("=== FIM DA INICIALIZACAO ===");
        System.out.println("========================================");
    }
}
