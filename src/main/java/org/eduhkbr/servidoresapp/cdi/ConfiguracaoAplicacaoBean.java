package org.eduhkbr.servidoresapp.cdi;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * EXEMPLO DE CDI - APPLICATION SCOPED BEAN
 *
 * Demonstra: Bean singleton da aplicacao
 * Ciclo de vida: Uma unica instancia compartilhada por toda aplicacao
 *
 * IMPORTANTE: @ApplicationScoped funciona nativamente em JBoss/WildFly/WebSphere
 * Em Spring Boot, use @org.springframework.context.annotation.ApplicationScope ou @Singleton
 */
@Named
@ApplicationScoped
public class ConfiguracaoAplicacaoBean {

    private final LocalDateTime inicializacao;
    private final DateTimeFormatter formatter;
    private int totalRequisicoes;

    public ConfiguracaoAplicacaoBean() {
        System.out.println("[CDI ApplicationScoped] Inicializando ConfiguracaoAplicacaoBean");
        this.inicializacao = LocalDateTime.now();
        this.formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        this.totalRequisicoes = 0;
        System.out.println("[CDI ApplicationScoped] Bean inicializado em: " +
            inicializacao.format(formatter));
    }

    /**
     * Incrementa contador global
     * ATENCAO: Use sincronizacao ou AtomicInteger em producao
     */
    public synchronized void incrementarRequisicoes() {
        totalRequisicoes++;
        System.out.println("[CDI ApplicationScoped] Total: " + totalRequisicoes);
    }

    public String getDataInicializacao() {
        return inicializacao.format(formatter);
    }

    public int getTotalRequisicoes() {
        return totalRequisicoes;
    }

    public String getVersaoAplicacao() {
        return "1.0.0";
    }

    public String getNomeAplicacao() {
        return "Servidores App - Jakarta EE";
    }
}

