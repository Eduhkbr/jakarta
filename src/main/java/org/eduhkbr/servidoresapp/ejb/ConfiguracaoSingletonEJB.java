package org.eduhkbr.servidoresapp.ejb;

import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * EXEMPLO DE EJB SINGLETON
 *
 * Demonstra: Session Bean Singleton - instancia unica compartilhada
 * Caracteristicas: Thread-safe, estado compartilhado, inicializacao automatica
 *
 * @Startup: Container cria o bean na inicializacao do servidor
 */
@Singleton
/*@Stateless
@RequestScoped
@SessionScoped
@ApplicationScoped*/
@Startup
public class ConfiguracaoSingletonEJB {

    private final AtomicInteger contadorRequisicoes;
    private final LocalDateTime dataInicializacao;
    private final DateTimeFormatter formatter;

    public ConfiguracaoSingletonEJB() {
        System.out.println("[EJB Singleton] Inicializando ConfiguracaoSingletonEJB...");
        this.contadorRequisicoes = new AtomicInteger(0);
        this.dataInicializacao = LocalDateTime.now();
        this.formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("[EJB Singleton] Singleton inicializado em: " +
            dataInicializacao.format(formatter));
    }

    /**
     * Incrementa contador de forma thread-safe
     */
    public int incrementarContador() {
        int novoValor = contadorRequisicoes.incrementAndGet();
        System.out.println("[EJB Singleton] Contador: " + novoValor);
        return novoValor;
    }

    public int getContadorRequisicoes() {
        return contadorRequisicoes.get();
    }

    public String getDataInicializacao() {
        return dataInicializacao.format(formatter);
    }

    /**
     * Calcula tempo de uptime da aplicacao
     */
    public String getUptime() {
        LocalDateTime agora = LocalDateTime.now();
        long segundos = java.time.Duration.between(dataInicializacao, agora).getSeconds();

        long horas = segundos / 3600;
        long minutos = (segundos % 3600) / 60;
        long segs = segundos % 60;

        return String.format("%02d:%02d:%02d", horas, minutos, segs);
    }

    public void resetarContador() {
        System.out.println("[EJB Singleton] Resetando contador");
        contadorRequisicoes.set(0);
    }
}

