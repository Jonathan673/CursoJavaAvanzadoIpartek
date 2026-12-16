package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia2.modelos.Carrito;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CarritoControllerServlet
 */
//@WebServlet("/carrito")
public class CarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Carrito carrito = (Carrito) request.getSession().getAttribute("carrito");

		String sId = request.getParameter("id");
		String sCantidad = request.getParameter("cantidad");

		Long id = sId == null ? null : Long.parseLong(sId);
		Integer cantidad = sCantidad == null ? null : Integer.parseInt(sCantidad);

		if (id != null && cantidad != null) {
			carrito.setCantidad(id, cantidad);
		}

		request.getRequestDispatcher("WEB-INF/vistas/admin/carrito.jsp").forward(request, response);
	}

}
