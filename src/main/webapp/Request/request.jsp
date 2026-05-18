<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	    
	    <h2>Dados Processados individualmente</h2>
	  <table border="1" cellpadding="5">
        <tr><th>Campo</th><th>Valor Processado</th></tr>
        <tr><td>Nome</td><td><c:out value="${nome}"/></td></tr>
        <tr><td>Email</td><td><c:out value="${email}"/></td></tr>
        <tr><td>Mensagem</td><td><c:out value="${mensagem}"/></td></tr>
    </table>
	
	    <h2>Conteúdo Integral do Corpo da Requisição</h2>
	    <p>Abaixo está o formato exato como os dados trafegaram na rede dentro do HTTP Body:</p>
	    <pre><c:out value="${rawBody}"/></pre>
	    
	    <br>
	    <a href="${pageContext.request.contextPath}/Request/RequestForm.jsp">Voltar ao Formulário</a>
</body>
</html>