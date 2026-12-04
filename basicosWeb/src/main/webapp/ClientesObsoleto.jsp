<!DOCTYPE html>
<%@page import="java.util.Optional"%>
<%@page import="com.ipartek.formacion.oop.pojos.Cliente"%>
<%@page import="com.ipartek.formacion.fabrica.Fabrica"%>
<%@page
	import="com.ipartek.formacion.oop.accesodatos.ProductoDaoCliente"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>CRUD del cliente</h1>
	<%
	ProductoDaoCliente dao = Fabrica.fabricar("dao.cliente");
	%>
	<h2>Obteniendo datos todos los clientes:</h2>

	<ul>
		<%
		for (Cliente cliente : dao.obtenerTodos()) {
		%>
		<li><%="Id: " + cliente.getId() + " Nombre: " + cliente.getNombre()%></li>
		<%
		}
		%>
	</ul>
	<br>
	<h2>Obteniendo datos de un cliente concreto</h2>

	<p>Por favor, introduce el id del cliente</p>
	<form action="" method="get">
		<input type="number" name="id" placeholder="Id del usuario">
		<button type="submit">Enviar</button>
	</form>
	<%
	String idParametro = request.getParameter("id");

	if (idParametro != null && !idParametro.isEmpty()) {

		long id = Long.parseLong(idParametro);

		Optional<Cliente> clienteOptional = dao.obtenerPorId(id);

		if (clienteOptional.isPresent()) {
			Cliente cliente = clienteOptional.get();
	%>
	<h2>Cliente encontrado:</h2>
	<p>
		ID:
		<%=cliente.getId()%></p>
	<p>
		Nombre:
		<%=cliente.getNombre()%></p>
	<%
	} else {
	%>
	<p>No se ha encontrado ningún cliente con ese ID.</p>
	<%
	}
	}
	%>
	<h2>Insertar un cliente</h2>
	<p>Introduzca los datos del nuevo cliente</p>
	<form action="" method="post">
		<input type="text" name="nombre" id="nombre"
			placeholder="Nombre del cliente"> <input type="text"
			name="apellidos" id="apellidos" placeholder="Apellidos del cliente">
		<input type="text" name="nif" id="apellidos	"
			placeholder="NIF del cliente">
		<button type="submit">Enviar</button>
	</form>

	<%
	String nombre = request.getParameter("nombre");
	String apellidos = request.getParameter("apellidos");
	String nif = request.getParameter("nif");

	if (nombre != null && apellidos != null && nif != null) {
		dao.insertar(new Cliente(null, nombre, apellidos, nif));
	%>
	<p>Se ha introducido correctamente al cliente, recargue la página
		para verlo en la lista</p>
	<%
	}
	%>
	<!--  -->
	<h2>Modificar un cliente</h2>
	<p>Introduzca el id del cliente que desea modificar</p>
	<form action="" method="get">
		<input type="number" name="id" placeholder="Id del usuario">
		<button type="submit">Buscar cliente</button>
	</form>

	<!-- mostrar los datos del cliente -->

	<%
	String idParam = request.getParameter("id");

	if (idParam != null && !idParam.isEmpty()) {

		long id = Long.parseLong(idParam);

		Optional<Cliente> clienteOptional = dao.obtenerPorId(id);

		if (clienteOptional.isPresent()) {

			Cliente cliente = clienteOptional.get();
	%>

	<h3>Modificar datos del cliente</h3>

	<form action="" method="post">

		<input type="hidden" name="id" value="<%=cliente.getId()%>"> <label>Nombre:</label>
		<input type="text" name="nombre" value="<%=cliente.getNombre()%>" required> 
		<input type="text" name="apellidos" value="<%=cliente.getApellidos()%>" required> 
		<input type="text" name="nif" value="<%=cliente.getNif()%>" required> 
		<br> <br>

		<button type="submit">Guardar cambios</button>

	</form>

	<%
	} else {
	%>
	<p>No se ha encontrado ningún cliente con ese ID.</p>
	<%
	}
	}
	%>

	<!-- Recoger datos y actualizar -->


	<%
	String idModificar = request.getParameter("id");
	nombre = request.getParameter("nombre");
	apellidos = request.getParameter("apellidos");
	nif = request.getParameter("nif");

	if (idModificar != null && nombre != null && apellidos != null && nif != null) {

		long id = Long.parseLong(idModificar);

		Optional<Cliente> clienteOptional = dao.obtenerPorId(id);

		if (clienteOptional.isPresent()) {

			Cliente cliente = clienteOptional.get();

			cliente.setNombre(nombre);
			cliente.setApellidos(apellidos);
			cliente.setNif(nif);

			dao.modificar(cliente);
	%>

	<p>¡Cliente modificado correctamente!</p>

	<%
	}
	}
	%>

	<!--  -->
<%-- 	<h2>Borrar un cliente</h2>
	<p>Introduzca los datos del cliente al que quiere eliminar</p>
	<form action="" method="get">
		<input type="number" name="id" placeholder="Id del usuario">
		<button type="submit">Enviar</button>
	</form>
	<%
	idParam = request.getParameter("id");

	if (idParam != null && !idParam.isEmpty()) {

		long id = Long.parseLong(idParam);

		Optional<Cliente> clienteOptional = dao.obtenerPorId(id);

		if (clienteOptional.isPresent()) {
			Cliente cliente = clienteOptional.get();
			dao.borrar(id);
	%>
	<h2>Cliente encontrado y eliminado:</h2>
	<p>
		ID:
		<%=cliente.getId()%></p>
	<p>
		Nombre:
		<%=cliente.getNombre()%></p>
	<%
	} else {
	%>
	<p>No se ha encontrado ningún cliente con ese ID.</p>
	<%
	}
	}
	%>
 --%>
</body>
</html>