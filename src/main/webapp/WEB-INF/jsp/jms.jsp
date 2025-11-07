<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>JMS - Integração</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .box { border:1px solid #ddd; padding:20px; max-width:600px; background:#fafafa; }
    </style>
</head>
<body>
<h1>JMS - Enviar Pedido</h1>
<div class="box">
    <form action="/integration/jms/send" method="post">
        <label>Produto ID (opcional): <input type="number" name="produtoId"/></label><br/>
        <label>Nome do Produto: <input type="text" name="nomeProduto" required/></label><br/>
        <label>Quantidade: <input type="number" name="quantidade" required value="1"/></label><br/>
        <label>Valor Total: <input type="number" step="0.01" name="valorTotal" required/></label><br/>
        <button type="submit">Enviar para Fila</button>
    </form>
    <c:if test="${not empty result}">
        <p><strong>Resultado:</strong> ${result}</p>
    </c:if>
    <p><a href="/">Voltar</a></p>
</div>
</body>
</html>

