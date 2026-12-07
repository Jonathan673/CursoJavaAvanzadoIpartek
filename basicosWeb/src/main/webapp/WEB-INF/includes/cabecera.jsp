<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="http://sargue.net/jsptags/time" prefix="javatime"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia</title>
<base href="${pageContext.request.contextPath}/">
</head>
<body>
	<h1>Esto es un título, no deberia ser h1 por SEO, es mejor meter
		texto o un logo directamente</h1>
	<ul>
		<%-- 		<li>Listado de productos: <a href="<c:url value="/admin/clientes"/>">Clientes</a></li>
		<li>Listado de productos: <a href="<c:url value="/admin/productos-listado.jsp"/>">Productos</a></li> --%>
		<!-- Gracias a la etiqueta base, podemoas escribir las url de la siguiente manera -->
		<li>Listado de productos: <a href="admin/clientes">Clientes</a></li>
		<li>Listado de productos: <a href="admin/productos-listado.jsp">Productos</a></li>
	</ul>