<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

	<h1>Amazonia2</h1>
	<h2>Listado</h2>
	<ul>
		<c:forEach items="${productos}" var="p">
			<li>${p.nombre}: <fmt:formatNumber type="currency"
					value="${p.precio}" /><a href="cf/ficha?id=${p.id}">Ver ficha</a></li>
		</c:forEach>
	</ul>
	
<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>