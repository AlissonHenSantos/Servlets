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
    <h1>Resultado do Teste de Status</h1>
    <p><strong>Código de Status retornado no Header:</strong> <c:out value="${statusCode}"/></p>
    <p><strong>Mensagem:</strong> <c:out value="${message}"/></p>
</body>
</html>