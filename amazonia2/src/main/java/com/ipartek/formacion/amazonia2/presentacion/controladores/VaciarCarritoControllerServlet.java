package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia2.modelos.Carrito;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/carrito/vaciar")
public class VaciarCarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		Carrito carrito = (Carrito) session.getAttribute("carrito");

		if(carrito != null) {
			
			carrito.vaciarCarrito();
		}

		// Mostrar la siguiente vista
		response.sendRedirect(request.getContextPath() + "/carrito");

	}
}