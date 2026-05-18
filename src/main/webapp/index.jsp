<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Servlet </title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.4.1/dist/css/bootstrap.min.css" integrity="sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh" crossorigin="anonymous">
</head>
<body>

	<header >
		<nav class="navbar">
			<ul class="navbar-nav d-flex">
				<li>
					<a href="/trabalhoWeb2/headers">
						header
					</a>
				</li>
				<li>
					<a href="${pageContext.request.contextPath}/Request/RequestForm.jsp">
						Manipulando requisição
					</a>
				</li>
				<li>
					<a href="/trabalhoWeb2/session">
						Coockies
					</a>
				</li>
				<li>
					<a href="/trabalhoWeb2/methods">
						Opções
					</a>
				</li>
				<li>
					<a href="/trabalhoWeb2/status">
						Status
					</a>
				</li>
			</ul>
		</nav>
	</header>

</body>
</html>