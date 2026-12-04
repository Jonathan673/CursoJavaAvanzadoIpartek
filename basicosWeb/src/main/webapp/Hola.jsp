<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<!-- <h1>Obteniendo datos del usuario</h1>
<p>Por favor, introduce los datos que te vamos a pedir</p>
	<form action="cuestionario" method="GET">
		<button type="submit">Empezar Cuestionario</button>
	</form> -->
<h1>Obteniendo datos del usuario</h1>
<p>Por favor, introduce los datos que te vamos a pedir</p>
	<form action="">
		<input name="nombre" placeholder="nombre">
<!-- 		<input name="edad" placeholder="edad">
		<input name="dni" placeholder="DNI"> -->
		<button type="submit">Enviar</button>
	</form>
	<p>Hola <%=request.getParameter("nombre")%></p>
</body>
</html>