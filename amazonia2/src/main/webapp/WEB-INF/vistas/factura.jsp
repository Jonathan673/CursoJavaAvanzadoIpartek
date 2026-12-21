<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<h2>Factura</h2>

<dl>
	<dt>Fecha</dt>
	<dd>${factura.fecha}</dd>
	<dt>Número</dt>
	<dd>${factura.numero}</dd>
	<dt>Nombre</dt>
	<dd>${factura.cliente.nombre}</dd>
	<dt>Apellidos</dt>
	<dd>${factura.cliente.apellidos}</dd>
	<dt>Nif</dt>
	<dd>${factura.cliente.nif}</dd>
</dl>

<table>
	<thead>
		<tr>
			<th>Nombre</th>
			<th>Precio</th>
			<th>Cantidad</th>
			<th>Importe</th>
			<th>IVA</th>
			<th>Total</th>
		</tr>

	</thead>
	<tbody>
		<c:forEach items="${carrito.lineas}" var="l">
			<tr>
				<td>${l.producto.nombre}</td>
				<td><fmt:formatNumber type="currency"
						value="${l.producto.precio}" /></td>
				<td><input name="cantidad" value="${l.cantidad}" readonly></td>
				<td><fmt:formatNumber type="currency" value="${l.importe}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.iva}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.total}" /></td>
			</tr>

		</c:forEach>
	</tbody>
	<tfoot>
		<tr>
			<td colspan="3"></td>
			<td><fmt:formatNumber type="currency" value="${factura.importe}" /></td>
			<td><fmt:formatNumber type="currency" value="${factura.iva}" /></td>
			<td><fmt:formatNumber type="currency" value="${factura.total}" /></td>
		</tr>
	</tfoot>
	<a href="comprar">Comprar</a>
</table>



<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>