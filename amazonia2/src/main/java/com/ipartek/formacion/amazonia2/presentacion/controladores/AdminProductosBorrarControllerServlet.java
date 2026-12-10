package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/productos/borrar")
public class AdminProductosBorrarControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String sId = request.getParameter("id");
		Long id = sId == null ? null : Long.parseLong(sId);
		if (id != null) {

			DaoProducto dao = Fabrica.fabricar("dao.producto");
			dao.borrar(id);
		}
		response.sendRedirect(request.getContextPath() + "/admin/productos");
	}
}
