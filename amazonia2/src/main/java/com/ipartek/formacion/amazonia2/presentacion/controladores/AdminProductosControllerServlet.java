package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//@WebServlet("/admin/productos")
public class AdminProductosControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Iterable<Producto>productos=dao.obtenerTodos();
		request.setAttribute("productos", productos);
		request.getRequestDispatcher("/WEB-INF/vistas/admin/productos/index.jsp").forward(request, response);
	}


}
