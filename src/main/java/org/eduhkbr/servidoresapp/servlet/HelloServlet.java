package org.eduhkbr.servidoresapp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * EXEMPLO DE SERVLET (Jakarta Servlet 6.0)
 *
 * O que este exemplo demonstra:
 * - Classe Java que processa requisicoes HTTP
 * - Anotacao @WebServlet para mapear URL
 * - Metodo doGet() para processar requisicoes
 * - Ciclo de vida: init() -> service() -> destroy()
 *
 * Fontes:
 * - Jakarta Servlet Specification: https://jakarta.ee/specifications/servlet/6.0/
 * - API Javadoc: https://jakarta.ee/specifications/servlet/6.0/apidocs/
 */
@WebServlet(
    name = "HelloServlet",
    urlPatterns = {"/hello", "/servlet/hello"},
    loadOnStartup = 1  // Carrega o servlet na inicializacao do servidor
)
public class HelloServlet extends HttpServlet {

    private int contadorVisitas = 0;

    /**
     * init() - Chamado UMA VEZ quando o servlet e carregado
     * Use para inicializacao de recursos (conexoes, configuracoes, etc)
     */
    @Override
    public void init() throws ServletException {
        super.init();
        System.out.println("[Servlet] HelloServlet inicializado!");
        contadorVisitas = 0;
    }

    /**
     * doGet() - Processa requisicoes HTTP GET
     * Parametros:
     * - HttpServletRequest: contem dados da requisicao (parametros, headers, sessao)
     * - HttpServletResponse: usado para construir a resposta (HTML, JSON, etc)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Incrementa contador (compartilhado entre todas as requisicoes)
        contadorVisitas++;

        // Pega parametro da URL: /hello?nome=Eduardo
        String nome = request.getParameter("nome");
        if (nome == null || nome.isEmpty()) {
            nome = "Visitante";
        }

        // Configura o tipo de conteudo da resposta
        response.setContentType("text/html;charset=UTF-8");

        // Escreve o HTML de resposta
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Exemplo Servlet</title>");
            out.println("<style>body { font-family: Arial; margin: 50px; }</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Exemplo de Servlet Jakarta</h1>");
            out.println("<p>Ola, <strong>" + nome + "</strong>!</p>");
            out.println("<p>Este servlet foi acessado <strong>" + contadorVisitas + "</strong> vezes.</p>");
            out.println("<hr>");
            out.println("<h3>Informacoes da Requisicao:</h3>");
            out.println("<ul>");
            out.println("<li>Metodo HTTP: " + request.getMethod() + "</li>");
            out.println("<li>URI: " + request.getRequestURI() + "</li>");
            out.println("<li>Protocolo: " + request.getProtocol() + "</li>");
            out.println("<li>User-Agent: " + request.getHeader("User-Agent") + "</li>");
            out.println("</ul>");
            out.println("<hr>");
            out.println("<p><a href='/hello?nome=Eduardo'>Testar com nome Eduardo</a></p>");
            out.println("<p><a href='/hello?nome=Maria'>Testar com nome Maria</a></p>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    /**
     * destroy() - Chamado quando o servlet e removido da memoria
     * Use para liberar recursos (fechar conexoes, arquivos, etc)
     */
    @Override
    public void destroy() {
        System.out.println("[Servlet] HelloServlet destruido. Total de visitas: " + contadorVisitas);
        super.destroy();
    }

    /**
     * getServletInfo() - Retorna informacoes sobre o servlet
     */
    @Override
    public String getServletInfo() {
        return "HelloServlet - Exemplo didatico de Jakarta Servlet";
    }
}

