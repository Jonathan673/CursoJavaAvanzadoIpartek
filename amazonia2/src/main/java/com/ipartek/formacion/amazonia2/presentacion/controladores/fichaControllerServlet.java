package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;
import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/ficha")
public class fichaControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String sId = request.getParameter("id");
		String sCantidad = request.getParameter("cantidad");
		Long id = Long.parseLong(sId);
		Integer cantidad = sCantidad == null? 1:  Integer.parseInt(sCantidad);
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Optional<Producto>producto = dao.obtenerPorId(id);
		request.setAttribute("producto", producto.orElse(null));
		request.setAttribute("cantidad", cantidad);
		request.getRequestDispatcher("/WEB-INF/vistas/ficha.jsp").forward(request, response);
	}

}
