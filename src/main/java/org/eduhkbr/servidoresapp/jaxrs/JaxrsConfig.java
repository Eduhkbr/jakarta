package org.eduhkbr.servidoresapp.jaxrs;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

/**
 * CONFIGURACAO JAX-RS para Spring Boot
 *
 * Usa ResourceConfig do Jersey (compativel com Spring Boot)
 * Registra automaticamente todos os @Path components
 */
@Configuration
public class JaxrsConfig extends ResourceConfig {

    public JaxrsConfig() {
        // Registra o ProdutoResource
        register(ProdutoResource.class);

        // Habilita package scanning para encontrar automaticamente recursos JAX-RS
        packages("org.eduhkbr.servidoresapp.jaxrs");

        System.out.println("[JAX-RS Config] Jersey configurado!");
        System.out.println("[JAX-RS Config] ProdutoResource registrado");
        System.out.println("[JAX-RS Config] Endpoints disponiveis em: /api/jaxrs/produtos/*");
    }

    @PostConstruct
    public void init() {
        System.out.println("[JAX-RS Config] Inicializacao completa!");
        System.out.println("[JAX-RS Config] Teste o endpoint: http://localhost:8080/api/jaxrs/produtos/hello");
    }
}

