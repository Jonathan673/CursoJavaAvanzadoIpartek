package com.ipartek.formacion.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hola")
public class HolaMundoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//esto es para poder recibir y enviar las tildes, hasta hace poco, eran líneas necesarias
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		String nombre = request.getParameter("nombre");
		String edad = request.getParameter("edad");
		String dni = request.getParameter("dni");
		response.getWriter().append("Como estan muchachos");
		response.setContentType("text/html");
		response.getWriter().printf("""
				<!DOCTYPE html>
				<html>
				<head>
					<meta charset="UTF-8">
					<title>Prueba</title>
				</head>
				<body>
				<p>Hola %s, %s años y con DNI: %s. Tus datos han sido robados con el mayor cuidado posible.</p>
				</body>
				</html>
				""", nombre == null ? "desconocido" : nombre.toUpperCase(),
				edad == null ? "muchos" : edad.toUpperCase(), dni == null ? "00000000g" : dni.toUpperCase());
	}
}

//	protected void doGet(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//		HttpSession session = request.getSession();
//		response.setContentType("text/html;charset=UTF-8");
//		
//		// Recuperamos los datos de la sesión para saber por qué paso vamos
//		String nombre = (String) session.getAttribute("nombre");
//		String ciudad = (String) session.getAttribute("ciudad");
//		
//		// PASO 1: Si no tenemos el nombre, pedimos los datos personales
//		if (nombre == null) {
//			response.getWriter().printf("""
//					<!DOCTYPE html>
//					<html>
//					<head><meta charset="UTF-8"><title>Paso 1: Datos Personales</title></head>
//					<body>
//					    <h1>Paso 1: Datos Personales</h1>
//					    <form action="cuestionario" method="POST">
//					        <input name="nombre" placeholder="Nombre" required><br><br>
//					        <input name="edad" placeholder="Edad" required><br><br>
//					        <input name="dni" placeholder="DNI" required><br><br>
//					        <button type="submit">Siguiente</button>
//					    </form>
//					</body>
//					</html>
//					""");
//		}
//		// PASO 2: Si ya tenemos los datos básicos pero falta la ciudad
//		else if (ciudad == null) {
//			response.getWriter().printf("""
//					<!DOCTYPE html>
//					<html>
//					<head><meta charset="UTF-8"><title>Paso 2: Ubicación</title></head>
//					<body>
//					    <h1>Hola %s, pasemos al siguiente nivel</h1>
//					    <form action="cuestionario" method="POST">
//					        <p>¿De qué ciudad nos escribes?</p>
//					        <input name="ciudad" placeholder="Ciudad" required><br><br>
//					        <button type="submit">Siguiente</button>
//					    </form>
//					</body>
//					</html>
//					""", nombre);
//		}
//		// PASO FINAL: Mostrar resumen completo con todos los datos acumulados
//		else {
//			String edad = (String) session.getAttribute("edad");
//			String dni = (String) session.getAttribute("dni");
//			
//			response.getWriter().printf("""
//					<!DOCTYPE html>
//					<html>
//					<head><meta charset="UTF-8"><title>Resumen del Cuestionario</title></head>
//					<body>
//					    <h1>¡Cuestionario Completado!</h1>
//					    <p><strong>Nombre:</strong> %s</p>
//					    <p><strong>Edad:</strong> %s</p>
//					    <p><strong>DNI:</strong> %s</p>
//					    <p><strong>Ciudad:</strong> %s</p>
//					    <br>
//					    <a href="Hola.html">Reiniciar cuestionario</a>
//					</body>
//					</html>
//					""", nombre, edad, dni, ciudad);
//			
//			// Limpiamos la sesión al terminar para que pueda empezar de nuevo si quiere
//			session.invalidate();
//		}
//	}
//	
//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//		
//		// Configuramos la codificación para evitar problemas con tildes o eñes
//		request.setCharacterEncoding("UTF-8");
//		HttpSession session = request.getSession();
//		
//		// Capturamos los parámetros que lleguen desde el formulario activo y los
//		// guardamos
//		String nombre = request.getParameter("nombre");
//		if (nombre != null)
//			session.setAttribute("nombre", nombre);
//		
//		String edad = request.getParameter("edad");
//		if (edad != null)
//			session.setAttribute("edad", edad);
//		
//		String dni = request.getParameter("dni");
//		if (dni != null)
//			session.setAttribute("dni", dni);
//		
//		String ciudad = request.getParameter("ciudad");
//		if (ciudad != null)
//			session.setAttribute("ciudad", ciudad);
//		
//		// Redirigimos de vuelta al doGet para que evalúe cuál es el siguiente paso a
//		// mostrar
//		response.sendRedirect("cuestionario");
//	}
//}