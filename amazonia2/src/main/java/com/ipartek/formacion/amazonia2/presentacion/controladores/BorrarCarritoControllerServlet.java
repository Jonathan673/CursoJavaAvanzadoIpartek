package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;
import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Carrito;
import com.ipartek.formacion.amazonia2.modelos.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/carrito/borrar")
public class BorrarCarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		HttpSession session = request.getSession();

		Carrito carrito = (Carrito) session.getAttribute("carrito");

		String sId = request.getParameter("id");

		// Convertir los datos que lo necesiten
		Long id = Long.parseLong(sId);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Optional<Producto> producto = dao.obtenerPorId(id);

//			carrito.quitarLinea(producto.get(), 1);
			
			carrito.quitarLinea(producto.get());
		}

		// Mostrar la siguiente vista
		response.sendRedirect(request.getContextPath() + "/carrito");

	}
//	protected void doGet(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//		String sId = request.getParameter("id");
//		Long id = sId == null ? null : Long.parseLong(sId);
//		if (id != null) {
//
//			DaoProducto dao = Fabrica.fabricar("dao.producto");
//			dao.borrar(id);
//		}
//		response.sendRedirect(request.getContextPath() + "/admin/productos");
//	}
}