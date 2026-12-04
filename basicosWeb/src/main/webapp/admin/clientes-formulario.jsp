<%@page import="com.ipartek.formacion.oop.pojos.Cliente"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="java.util.Optional"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.fabrica.Fabrica"%>
<%@page
	import="com.ipartek.formacion.oop.accesodatos.ProductoDaoProfesor"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulario de clientes</title>
</head>
<body>
	<%
	Cliente c = (Cliente) request.getAttribute("cliente");
	%>
	<form action="formulario" method="post">
			<input name="id" type="hidden" value="<%=c != null ? c.getId() : ""%>" readonly > 
			<input name="nombre" placeholder="Nombre" value="<%=c != null ? c.getNombre() : ""%>"> 
			<input name="apellidos" placeholder="apellidos" value="<%=c != null ? c.getApellidos() : ""%>"> 
			<input name="nif" placeholder="nif" value="<%=c != null ? c.getNif() : ""%>">
		<button>Guardar</button>
	</form>
</body>
</html>