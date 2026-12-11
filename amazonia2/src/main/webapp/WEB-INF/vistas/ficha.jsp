<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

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
	<a href="carrito/agregar?id=${producto.id}">Agregar al carrito</a>
</c:if>
<c:if test="${producto == null}">
	<h2>No hay nada</h2>
</c:if>
<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>