<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<body>
    <ul>
        <c:forEach var="method" items="${methodsList}">
            <li><strong><c:out value="${method}"/></strong></li>
        </c:forEach>
    </ul>
</body>
</html>