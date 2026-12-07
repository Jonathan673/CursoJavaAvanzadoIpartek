
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulario de clientes</title>
</head>
<body>
	<form action="formulario" method="post">
			<input name="id" type="hidden" value="${clientes.id}" readonly > 
			<input name="nombre" placeholder="Nombre" value="${cliente.nombre}"> 
			<input name="apellidos" placeholder="apellidos" value="${cliente.apellidos}"> 
			<input name="nif" placeholder="nif" value="${cliente.nif}">
		<button>Guardar</button>
	</form>
</body>
</html>