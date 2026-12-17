<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<h2>Carrito</h2>

<table>
	<thead>
		<tr>
			<th>Nombre</th>
			<th>Precio</th>
			<th>Cantidad</th>
			<th>Importe</th>
			<th>IVA</th>
			<th>Total</th>
			<th>Opciones</th>
		</tr>

	</thead>
	<tbody>
		<c:forEach items="${carrito.lineas}" var="l">
			<tr>
				<td>${l.producto.nombre}</td>
				<td><fmt:formatNumber type="currency"
						value="${l.producto.precio}" /></td>
				<td><form action="carrito">
						<input type="hidden" name="id" value="l.producto.id"> <a
							href="carrito?id=${l.producto.id}&cantidad=${l.cantidad-1}">-</a>
						<input name="cantidad" value="${l.cantidad}"> <a
							href="carrito?id=${l.producto.id}&cantidad=${l.cantidad+1}">+</a>
					</form></td>
				<td><fmt:formatNumber type="currency" value="${l.importe}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.iva}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.total}" /></td>
				<td><a href="carrito/borrar?id=${l.producto.id}">Quitar
						producto</a></td>
			</tr>

		</c:forEach>
	</tbody>
	<tfoot>
		<tr>
			<td colspan="3"></td>
			<td><fmt:formatNumber type="currency" value="${carrito.importe}" /></td>
			<td><fmt:formatNumber type="currency" value="${carrito.iva}" /></td>
			<td><fmt:formatNumber type="currency" value="${carrito.total}" /></td>
			<td><a href="carrito/vaciar">vaciar carrito</a></td>
		</tr>
	</tfoot>
		<a href="comprar">Comprar</a>
</table>



<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>