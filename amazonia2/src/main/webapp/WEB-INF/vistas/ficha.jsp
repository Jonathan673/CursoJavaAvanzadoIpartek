<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ficha de ${producto.nombre}</title>
</head>
<body>
	<h1>Amazonia2</h1>

	<c:if test="${producto != null}">
		<h2>Ficha de ${producto.nombre}</h2>
		<dl>
			<dt>Nombre</dt>
			<dd>${producto.nombre}</dd>
			<dt>Precio</dt>
			<dd>
				<fmt:formatNumber type="currency" value="${producto.precio}" />
			</dd>
		</dl>
	</c:if>
	<c:if test="${producto == null}">
		<h2>No hay nada</h2>
	</c:if>
</body>
</html>