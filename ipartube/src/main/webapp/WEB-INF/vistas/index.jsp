<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:if test="${sessionScope.usuario != null}">
		<dl>
			<dt>Usuario</dt>
			<dd>${sessionScope.usuario.nombre}</dd>
		</dl>

	</c:if>
	<h2>canales</h2>
	<ul>
		<c:forEach items="${canales}" var="c">
			<li>${c.nombre}: (${c.usuario.nombre})</li>

		</c:forEach>
		<h2>videos</h2>
		<c:forEach items="${videos}" var="v">
			<li>${v.titulo}</li>
			<li>${v.titulo}<iframe width="560" height="315" src="${v.url}"
					title="YouTube video player" frameborder="0"
					allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
					referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe></li>

		</c:forEach>


	</ul>
</body>
</html>