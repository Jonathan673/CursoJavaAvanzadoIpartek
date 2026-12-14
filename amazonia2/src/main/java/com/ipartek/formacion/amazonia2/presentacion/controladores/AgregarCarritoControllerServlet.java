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

@WebServlet("/carrito/agregar")
public class AgregarCarritoControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Recoger la información de la petición
		HttpSession session = request.getSession();

		Carrito carrito = (Carrito) session.getAttribute("carrito");

		String sId = request.getParameter("id");
		String sCantidad = request.getParameter("cantidad");

		// Convertir los datos que lo necesiten
		Long id = Long.parseLong(sId);
		Integer cantidad = Integer.parseInt(sCantidad);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Optional<Producto> producto = dao.obtenerPorId(id);

		// Crear modelo para la siguiente vista
		// gracias al listener creado, estas líneas no son necesarias porque ya sabemos
		// que el carrito esta creado.
//		if (carrito == null) {
//			carrito = new Carrito();
//			session.setAttribute("carrito", carrito);
//		}

		carrito.agregarLinea(producto.get(), cantidad);

		// Mostrar la siguiente vista
		response.sendRedirect(request.getContextPath() + "/carrito");

	}
}