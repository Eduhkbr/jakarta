package org.eduhkbr.servidoresapp;

import org.eduhkbr.servidoresapp.jpa.Produto;
import org.eduhkbr.servidoresapp.jpa.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * INICIALIZACAO DE DADOS
 *
 * Popula banco com dados iniciais para testes
 * CommandLineRunner executa apos startup da aplicacao
 */
@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ProdutoRepository repository) {
        return args -> {
            System.out.println("========================================");
            System.out.println("INICIALIZANDO DADOS DE TESTE");
            System.out.println("========================================");

            // Cria produtos de exemplo
            Produto p1 = new Produto("Notebook Dell", 3500.00,
                "Notebook Dell Inspiron 15, i5, 8GB RAM", 10);

            Produto p2 = new Produto("Mouse Logitech", 89.90,
                "Mouse wireless Logitech MX Master 3", 50);

            Produto p3 = new Produto("Teclado Mecanico", 450.00,
                "Teclado mecanico RGB Redragon", 25);

            Produto p4 = new Produto("Monitor LG", 1200.00,
                "Monitor LG 27 polegadas 4K", 15);

            Produto p5 = new Produto("Webcam Logitech", 320.00,
                "Webcam Full HD 1080p", 30);

            // Salva no banco
            repository.save(p1);
            repository.save(p2);
            repository.save(p3);
            repository.save(p4);
            repository.save(p5);

            System.out.println("5 produtos criados com sucesso!");
            System.out.println("========================================");
        };
    }
}

