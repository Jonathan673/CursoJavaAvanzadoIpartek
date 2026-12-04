<%@page import="com.ipartek.formacion.oop.pojos.Cliente"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page
	import="com.ipartek.formacion.oop.accesodatos.ProductoDaoProfesor"%>
<%@page import="com.ipartek.formacion.fabrica.Fabrica"%>
<%@page
	import="com.ipartek.formacion.oop.accesodatos.ProductoDaoCliente"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Administración:Listado clientes</title>
</head>
<body>
	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Nombre</th>
				<th>Apellidos</th>
				<th>Nif</th>
				<th>OPCIONES</th>
			</tr>
		</thead>
		<tbody>
			<%
			@SuppressWarnings("unchecked")
			Iterable<Cliente> clientes = (Iterable<Cliente>) request.getAttribute("clientes");
			for (Cliente c : clientes) {
			%>
			<tr>
				<td><%=c.getId()%></td>
				<td><%=c.getNombre()%></td>
				<td><%=c.getApellidos()%></td>
				<td><%=c.getNif()%></td>
				<td><a href="clientes/formulario?id=<%=c.getId()%>">Editar</a></td>
				<td><a
					href="clientes/borrar?id=<%=c.getId()%>">Borrar</a></td>
			</tr>
			<%
			}
			%>
		</tbody>
		<tfoot>
			<tr>
				<td colspan="5"></td>
				<td><a href="clientes/formulario">Insertar</a></td>
			</tr>
		</tfoot>
	</table>
</body>
</html>