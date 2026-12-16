<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<%-- 	<h1>Amazonia2</h1>
	<h2>Listado</h2>
	<ul>
		<c:forEach items="${productos}" var="p">
			<li>${p.nombre}: <fmt:formatNumber type="currency"
					value="${p.precio}" /><a href="cf/ficha?id=${p.id}">Ver ficha</a></li>
		</c:forEach>
	</ul> --%>

<h1>Amazonia2</h1>
<section>
	<h2>Listado de productos</h2>
	<article class="listadoProductos">

		<c:forEach items="${productos}" var="p">
			<div class="producto">
				<div class="imagen">esto es una imagen, lo juro</div>
				<h3>${p.nombre}</h3>
				<p>
					<fmt:formatNumber type="currency" value="${p.precio}" />
				</p>

				<a href="ficha?id=${p.id}" class="btnFichaProducto">Ver ficha</a>

			</div>
		</c:forEach>

	</article>


</section>
<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>