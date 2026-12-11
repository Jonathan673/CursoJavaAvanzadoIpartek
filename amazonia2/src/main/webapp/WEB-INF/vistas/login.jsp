<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<h1>formulario</h1>

<form action="login" method="post">

<%-- 	<input type="hidden" name="id" value="${producto.id}">
 --%>	<input name="email"  placeholder="correo">
	<input name="pass"  placeholder="Pass">

	<button>Guardar</button>

</form>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>