<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.eduhkbr.servidoresapp.jpa.Produto" %>
<!DOCTYPE html>
<html>
<head>
    <title>Exemplo JSP - Lista de Produtos</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 50px;
            background-color: #f5f5f5;
        }
        .container {
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            color: #333;
            border-bottom: 3px solid #4CAF50;
            padding-bottom: 10px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th {
            background-color: #4CAF50;
            color: white;
            padding: 12px;
            text-align: left;
        }
        td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        .badge {
            padding: 5px 10px;
            border-radius: 3px;
            font-size: 12px;
            font-weight: bold;
        }
        .badge-success {
            background-color: #4CAF50;
            color: white;
        }
        .badge-danger {
            background-color: #f44336;
            color: white;
        }
        .info-box {
            background-color: #e3f2fd;
            padding: 15px;
            border-left: 4px solid #2196F3;
            margin-bottom: 20px;
        }
        .back-link {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .back-link:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Exemplo JSP - Jakarta Server Pages</h1>

        <div class="info-box">
            <strong>Tecnologia:</strong> Jakarta Server Pages 3.1 (usando Scriptlets)<br>
            <strong>Fonte:</strong> https://jakarta.ee/specifications/pages/3.1/<br>
        </div>

        <%
            List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");

            if (produtos != null && !produtos.isEmpty()) {
        %>
            <h2>Lista de Produtos (<%= produtos.size() %> itens)</h2>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Preço</th>
                        <th>Estoque</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (Produto produto : produtos) {
                    %>
                    <tr>
                        <td><%= produto.getId() %></td>
                        <td><%= produto.getNome() %></td>
                        <td>R$ <%= String.format("%.2f", produto.getPreco()) %></td>
                        <td><%= produto.getEstoque() %></td>
                        <td>
                            <%
                                if (produto.getAtivo()) {
                            %>
                                <span class="badge badge-success">ATIVO</span>
                            <%
                                } else {
                            %>
                                <span class="badge badge-danger">INATIVO</span>
                            <%
                                }
                            %>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        <%
            } else {
        %>
            <div class="info-box">
                <strong>Nenhum produto cadastrado.</strong>
            </div>
        <%
            }
        %>

        <a href="/" class="back-link">Voltar para Inicio</a>

        <hr style="margin-top: 30px;">
        <h3>Tecnologias Demonstradas:</h3>
        <ul>
            <li><strong>JSP Scriptlets:</strong> &lt;% codigo java %&gt;</li>
            <li><strong>JSP Expressions:</strong> &lt;%= expressao %&gt;</li>
            <li><strong>JSP Directives:</strong> &lt;%@ page ... %&gt;</li>
            <li><strong>Loops:</strong> for-each em Java</li>
            <li><strong>Condicionais:</strong> if-else em Java</li>
        </ul>
    </div>
</body>
</html>

