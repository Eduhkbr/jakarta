<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>JTA - Integração</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .box { border:1px solid #ddd; padding:20px; max-width:600px; background:#fafafa; }
    </style>
</head>
<body>
<h1>JTA - Processar Pedido (Transacao Distribuida)</h1>
<div class="box">
    <form action="/integration/jta/process" method="post">
        <label>Produto ID: <input type="number" name="produtoId" required value="1"/></label><br/>
        <label>Quantidade: <input type="number" name="quantidade" required value="1"/></label><br/>
        <button type="submit">Processar Transacao</button>
    </form>
    <c:if test="${not empty jtaResult}">
        <p><strong>Resultado:</strong> ${jtaResult}</p>
    </c:if>
    <p><a href="/">Voltar</a></p>
</div>
</body>
</html>

