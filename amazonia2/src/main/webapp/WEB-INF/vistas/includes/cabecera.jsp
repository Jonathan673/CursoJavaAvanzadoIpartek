<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia</title>
<base href="${pageContext.request.contextPath}/" />
<link rel="stylesheet" href="css/amazonia.css">
</head>
<body>
	<h1>Amazonia</h1>
	<c:if test="${sessionScope.usuario != null}">
		<h2>Hola ${sessionScope.usuario.email}</h2>
	</c:if>
	<ul>
		<li><a href="index">Principal</a></li>
		<c:if test="${sessionScope.usuario == null}">
			<li><a href="index">Registrarse</a></li>
		</c:if>
		<c:if test="${sessionScope.usuario != null}">
			<li><a href="admin/productos">Lista productos</a></li>
		</c:if>
		<li><a href="carrito">Carrito</a></li>
		<c:choose>
			<c:when test="${sessionScope.usuario == null}">
				<li><a href="login">Log In</a></li>
			</c:when>
			<c:otherwise>
				<li><a href="logout">Log Out</a></li>
			</c:otherwise>
		</c:choose>
	</ul>