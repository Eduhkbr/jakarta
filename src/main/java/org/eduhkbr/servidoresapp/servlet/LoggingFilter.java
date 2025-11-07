package org.eduhkbr.servidoresapp.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * EXEMPLO DE SERVLET FILTER
 *
 * Demonstra: Filtros interceptam requisicoes ANTES de chegarem ao servlet
 * Pattern: Chain of Responsibility
 * Uso: Logging, autenticacao, CORS, compressao
 */
@WebFilter(filterName = "LoggingFilter", urlPatterns = {"/*"})
public class LoggingFilter implements Filter {

    private DateTimeFormatter formatter;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[Filter] LoggingFilter inicializado");
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String timestamp = LocalDateTime.now().format(formatter);
        String metodo = httpRequest.getMethod();
        String uri = httpRequest.getRequestURI();

        System.out.println("[Filter] [" + timestamp + "] " + metodo + " " + uri);

        long inicio = System.currentTimeMillis();
        chain.doFilter(request, response);
        long duracao = System.currentTimeMillis() - inicio;

        System.out.println("[Filter] Requisicao processada em " + duracao + "ms");
    }

    @Override
    public void destroy() {
        System.out.println("[Filter] LoggingFilter destruido");
    }
}

