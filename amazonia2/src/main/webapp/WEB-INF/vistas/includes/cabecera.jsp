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
<base href="${pageContext.request.contextPath}/cf/" />
<link rel="stylesheet" href="../css/amazonia.css">
</head>
<body>
	<div class="cabecera">
		<p>Amazonia</p>
		<c:if test="${sessionScope.usuario != null}">
			<p>Hola ${sessionScope.usuario.email}</p>
			<%-- <c:if test="${sessionScope.usuario !=null}">
				<p>Hola ${sessionScope.usuario.cliente.get().nombre}</p>
			</c:if> --%>
		</c:if>
		<ul class="menuCabecera">
			<li><a href="">Principal</a></li>
			<c:if test="${sessionScope.usuario == null}">
				<li><a href="">Registrarse</a></li>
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
	</div>