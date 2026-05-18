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
    <c:choose>
        <c:when test="${isFirstVisit}">
            <h1>Primeira visita. Cookie 'X' foi definido com sucesso!</h1>
        </c:when>
        <c:otherwise>
            <h1>Bem-vindo de volta, usuário '<c:out value="${nomeUsuario}"/>'</h1>
        </c:otherwise>
    </c:choose>
</body>
</html>