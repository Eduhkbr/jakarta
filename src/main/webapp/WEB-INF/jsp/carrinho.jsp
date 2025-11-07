<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Carrinho de Compras</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 60%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background: #f4f4f4; }
        .actions { margin-top: 10px; }
        .item-actions { display:flex; gap:8px; }
    </style>
</head>
<body>
<h1>Carrinho de Compras</h1>

<c:if test="${not empty carrinho}">
    <p><strong>ID:</strong> ${carrinho.carrinhoId}</p>
    <p><strong>Quantidade de Itens:</strong> ${carrinho.quantidadeItens}</p>
    <p><strong>Valor Total:</strong> R$ ${carrinho.valorTotal}</p>
</c:if>

<h2>Itens no Carrinho</h2>
<c:if test="${not empty carrinho and not empty carrinho.itens}">
    <div style="border:1px solid #ddd; padding:10px; max-width:70%; background:#fafafa;">
        <table>
            <thead>
                <tr>
                    <th>Produto</th>
                    <th>Preço (R$)</th>
                    <th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${carrinho.itens}" var="item" varStatus="status">
                    <tr>
                        <td>${item.produto}</td>
                        <td>${item.preco}</td>
                        <td>
                            <div class="item-actions">
                                <form action="/carrinho/remover" method="post" style="display:inline">
                                    <input type="hidden" name="index" value="${status.index}" />
                                    <button type="submit">Remover</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</c:if>
<c:if test="${empty carrinho.itens}">
    <p>O carrinho está vazio.</p>
</c:if>

<h2>Adicionar Item</h2>
<form action="/carrinho/adicionar" method="post">
    <label>Produto: <input type="text" name="produto" required/></label><br/>
    <label>Preco: <input type="number" step="0.01" name="preco" required/></label><br/>
    <button type="submit">Adicionar</button>
</form>

<form action="/carrinho/limpar" method="post" class="actions">
    <button type="submit">Limpar Carrinho</button>
</form>

</body>
</html>
