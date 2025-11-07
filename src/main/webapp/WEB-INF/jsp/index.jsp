<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Jakarta EE</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            border-radius: 10px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            overflow: hidden;
        }

        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 40px;
            text-align: center;
        }

        .header h1 {
            font-size: 2.5em;
            margin-bottom: 10px;
        }

        .header p {
            font-size: 1.2em;
            opacity: 0.9;
        }

        .content {
            padding: 40px;
        }

        .tech-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 20px;
            margin-top: 30px;
        }

        .tech-card {
            border: 2px solid #e0e0e0;
            border-radius: 8px;
            padding: 20px;
            transition: all 0.3s ease;
        }

        .tech-card:hover {
            border-color: #667eea;
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.3);
            transform: translateY(-5px);
        }

        .tech-card h3 {
            color: #667eea;
            margin-bottom: 15px;
            font-size: 1.5em;
        }

        .tech-card p {
            color: #666;
            margin-bottom: 15px;
            line-height: 1.6;
        }

        .tech-card .links {
            display: flex;
            flex-direction: column;
            gap: 10px;
        }

        .tech-card a {
            display: inline-block;
            padding: 10px 15px;
            background: #667eea;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            transition: background 0.3s;
            text-align: center;
        }

        .tech-card a:hover {
            background: #764ba2;
        }

        .info-box {
            background: #f0f4ff;
            border-left: 4px solid #667eea;
            padding: 20px;
            margin-bottom: 30px;
            border-radius: 5px;
        }

        .info-box h2 {
            color: #667eea;
            margin-bottom: 10px;
        }

        .footer {
            background: #f5f5f5;
            padding: 20px;
            text-align: center;
            color: #666;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Exemplos Jakarta EE</h1>
            <p>Demonstracao pratica das principais tecnologias Java Enterprise</p>
        </div>

        <div class="content">
            <div class="info-box">
                <h2>Bem-vindo!</h2>
                <p>Este projeto demonstra 8 tecnologias Jakarta EE.</p>
                <p>Clique nos links abaixo para explorar cada tecnologia.</p>
            </div>

            <div class="tech-grid">
                <!-- SERVLETS -->
                <div class="tech-card">
                    <h3>1. Servlets</h3>
                    <p>Jakarta Servlet 6.0 - Processamento de requisicoes HTTP</p>
                    <div class="links">
                        <a href="/hello">Hello Servlet</a>
                        <a href="/hello?nome=Eduardo">Servlet com parametro</a>
                    </div>
                </div>

                <!-- JSP -->
                <div class="tech-card">
                    <h3>2. JSP</h3>
                    <p>Jakarta Server Pages 3.1 - Templates dinamicos com JSTL</p>
                    <div class="links">
                        <a href="/jsp/produtos">Lista de Produtos (JSP)</a>
                    </div>
                </div>

                <!-- JPA -->
                <div class="tech-card">
                    <h3>3. JPA</h3>
                    <p>Jakarta Persistence 3.1 - ORM com Hibernate</p>
                    <div class="links">
                        <a href="/h2-console" target="_blank">Console H2 Database</a>
                        <a href="/api/produtos">API REST (Spring)</a>
                    </div>
                </div>

                <!-- JAX-RS -->
                <div class="tech-card">
                    <h3>4. JAX-RS</h3>
                    <p>Jakarta RESTful Web Services 3.1 - API REST com Jersey</p>
                    <div class="links">
                        <a href="/api/jaxrs/produtos/hello">Hello JAX-RS</a>
                        <a href="/api/jaxrs/produtos">Produtos (JAX-RS)</a>
                    </div>
                </div>

                <!-- EJB -->
                <div class="tech-card">
                    <h3>5. EJB</h3>
                    <p>Enterprise JavaBeans 4.0 - Session Beans</p>
                    <div class="links">
                        <p style="font-size: 0.9em; margin: 0;">
                            <strong>Nota:</strong> EJBs funcionam nativamente em JBoss/WildFly/WebSphere
                        </p>
                    </div>
                </div>

                <!-- JMS -->
                <div class="tech-card">
                    <h3>6. JMS</h3>
                    <p>Jakarta Messaging 3.1 - Mensageria assincrona</p>
                    <div class="links">
                        <p style="font-size: 0.9em; margin: 0;">
                            <strong>ActiveMQ Artemis</strong> embutido rodando
                        </p>
                        <a href="/integration/jms">Painel JMS (JSP)</a>
                    </div>
                </div>

                <!-- JTA -->
                <div class="tech-card">
                    <h3>7. JTA</h3>
                    <p>Jakarta Transactions 2.0 - Transacoes distribuidas</p>
                    <div class="links">
                        <p style="font-size: 0.9em; margin: 0;">
                            Coordena transacoes entre Banco + JMS
                        </p>
                        <a href="/integration/jta">Painel JTA (JSP)</a>
                    </div>
                </div>

                <!-- CDI -->
                <div class="tech-card">
                    <h3>8. CDI</h3>
                    <p>Contexts and Dependency Injection 4.0</p>
                    <div class="links">
                        <p style="font-size: 0.9em; margin: 0;">
                            <strong>Nota:</strong> CDI funciona nativamente em JBoss/WildFly/WebSphere
                        </p>
                    </div>
                </div>
            </div>

            <div class="info-box" style="margin-top: 40px;">
                <p><strong>H2 Console:</strong> <code>/h2-console</code> (JDBC: jdbc:h2:mem:servidoresdb, User: sa)</p>
            </div>
        </div>

        <div class="footer">
            <p><strong>Projeto:</strong> servidores-app | <strong>Tecnologias:</strong> Spring Boot 3.5.7 + Jakarta EE 10 + Java 21</p>
        </div>
    </div>
</body>
</html>
