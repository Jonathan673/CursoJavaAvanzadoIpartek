<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<h1>Administración</h1>
<h2>Listado de productos</h2>
<table>
	<thead>
		<tr>
			<th>Id</th>
			<th>Nombre</th>
			<th>Precio</th>
			<th>Opciones</th>
		</tr>
	</thead>
	<tbody>
		<c:forEach items="${productos}" var="p">
			<tr>
				<td>${p.id}</td>
				<td>${p.nombre}</td>
				<td><fmt:formatNumber type="currency" value="${p.precio}" /></td>
				<td><a href="admin/productos/formulario?id=${p.id}">Editar</a></td>
				<td><a href="admin/productos/borrar?id=${p.id}">Borrar</a></td>
			</tr>
		</c:forEach>

	</tbody>
	<tfoot>
		<tr>
			<td colspan="3"></td>
			<td><a href="admin/productos/formulario">Añadir</a></td>
		</tr>
	</tfoot>
</table>
<%@ include file="/WEB-INF/vistas/includes/pie.jsp" %>