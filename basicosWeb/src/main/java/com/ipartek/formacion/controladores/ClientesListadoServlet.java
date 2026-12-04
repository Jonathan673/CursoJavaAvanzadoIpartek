package com.ipartek.formacion.controladores;

import java.io.IOException;

import com.ipartek.formacion.fabrica.Fabrica;
import com.ipartek.formacion.oop.accesodatos.ProductoDaoCliente;
import com.ipartek.formacion.oop.pojos.Cliente;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/clientes")
public class ClientesListadoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//recoger informacion (en el caso de este listado no lo voy a necesitar)
		
		//convertir los datos que necesitan (en el caso de este listado no lo voy a necesitar)
		
		//crear modelos basados en esos datos (en el caso de este listado no lo voy a necesitar)
		
		//ejecutar la logica de negocio (saco los clientes del dao)
		ProductoDaoCliente dao = Fabrica.fabricar("dao.cliente");
		Iterable<Cliente> clientes = dao.obtenerTodos();
		//crear modelo para la siguiente vista (le paso la lista por la request)
		request.setAttribute("clientes", clientes);
		//mostrar la siguiente vista (le estoy pasando las cosas a la jsp)
		request.getRequestDispatcher("/admin/clientes-listado.jsp").forward(request, response);
	}
}