<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page
	import="com.ipartek.formacion.oop.accesodatos.ProductoDaoProfesor"%>
<%@page import="com.ipartek.formacion.fabrica.Fabrica"%>
<%@page
	import="com.ipartek.formacion.oop.accesodatos.ProductoDaoCliente"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
ProductoDaoProfesor dao = Fabrica.fabricar("dao.producto");
String opcion = request.getParameter("opcion");
if (opcion != null) {
	switch (opcion) {
	case "borrar":
		Long id = Long.parseLong(request.getParameter("id"));
		dao.borrar(id);
		System.out.println("borrando");
		break;
	}
}
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Administración:Listado Productos</title>
</head>
<body>
	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Nombre</th>
				<th>Precio</th>
				<th>OPCIONES</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (Producto p : dao.obtenerTodos()) {
			%>
			<tr>
				<td><%=p.getId()%></td>
				<td><%=p.getNombre()%></td>
				<td><%=p.getPrecio()%></td>
				<td><a href="productos-formulario.jsp?id=<%=p.getId()%>">Editar</a></td>
				<td><a href="productos-listado.jsp?opcion=borrar&id=<%=p.getId()%>">Borrar</a></td>
			</tr>
			<%
			}
			%>
		</tbody>
		<tfoot>
			<tr>
				<td colspan="4"></td>
				<td><a href="productos-formulario.jsp">Insertar</a></td>
			</tr>
		</tfoot>
	</table>
</body>
</html>