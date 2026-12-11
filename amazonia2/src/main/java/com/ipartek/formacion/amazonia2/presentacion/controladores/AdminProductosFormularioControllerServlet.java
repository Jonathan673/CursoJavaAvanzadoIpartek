package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;
import java.math.BigDecimal;

import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/productos/formulario")
public class AdminProductosFormularioControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//recibimos la info
		String sId = request.getParameter("id");
		//convertimos los dato que sean necesairos
		Long id = sId == null ? null : Long.parseLong(sId);
		//crear modelos de datos
		//ejecutar la logica de megocio
		if (id != null) {

			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Producto producto = dao.obtenerPorId(id).orElse(null);
			//crear modelo para la siguiente vista
			request.setAttribute("producto", producto);
		}
		//mostrar la siguiente vista
		request.getRequestDispatcher("/WEB-INF/vistas/admin/productos/formulario.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// recoger informacion de la peticion
		String sId = request.getParameter("id");
		String nombre = request.getParameter("nombre");
		String sPrecio = request.getParameter("precio");
		// convertir los datos que lo necesitan
		Long id = sId.isBlank() ? null : Long.parseLong(sId);
		BigDecimal precio = new BigDecimal(sPrecio);
		// crear modelos basados en datos
		Producto producto = new Producto(id, nombre, precio);
		// ejecutar la logica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		if (id == null) {
			dao.insertar(producto);
		} else {
			dao.modificar(producto);
		}
		// Crear modelo para la siguiente vista
		// mostrar la siguiente vista
		response.sendRedirect(request.getContextPath() + "/admin/productos");
	}
}
