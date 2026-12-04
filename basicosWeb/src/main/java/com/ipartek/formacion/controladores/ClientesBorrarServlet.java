package com.ipartek.formacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.ProductoDaoCliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/clientes/borrar")
public class ClientesBorrarServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//recoger informacion (en el caso le paso la id)
		String sId = request.getParameter("id");
		//convertir los datos que necesitan (en el caso de este listado no lo voy a necesitar)
		Long id = Long.parseLong(sId);
		//crear modelos basados en esos datos ()
		
		//ejecutar la logica de negocio (saco los clientes del dao)
		ProductoDaoCliente dao = Fabrica.fabricar("dao.cliente");
		dao.borrar(id);
		//crear modelo para la siguiente vista ()
		//mostrar la siguiente vista (el sendRedirect utiliza el punto de vista del cliente)
		response.sendRedirect("../clientes");
	}
}