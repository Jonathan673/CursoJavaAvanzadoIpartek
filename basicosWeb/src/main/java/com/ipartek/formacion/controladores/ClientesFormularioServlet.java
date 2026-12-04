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

@WebServlet("/admin/clientes/formulario")
public class ClientesFormularioServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// recoger informacion (en el caso le paso la id)
		String sId = request.getParameter("id");
		// convertir los datos que necesitan (en el caso, necesitamos que el id sea
		// Long)
		Long id = sId == null || sId.isBlank() ? null : Long.parseLong(sId);
		// crear modelos basados en esos datos ()

		// ejecutar la logica de negocio (saco el clientes del dao)
		ProductoDaoCliente dao = Fabrica.fabricar("dao.cliente");
		Cliente cliente = null;
		if (id != null) {

			cliente = dao.obtenerPorId(id).orElse(null);
		}

		// crear modelo para la siguiente vista ()
		request.setAttribute("cliente", cliente);
		// mostrar la siguiente vista
		request.getRequestDispatcher("/admin/clientes-formulario.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// recoger informacion
		String sId = request.getParameter("id");
		String nombre = request.getParameter("nombre");
		String apellidos = request.getParameter("apellidos");
		String nif = request.getParameter("nif");
		// convertir los datos que necesitan
		Long id = sId == null || sId.isBlank() ? null : Long.parseLong(sId);
		// crear modelos basados en esos datos
		Cliente cliente = new Cliente(id, nombre, apellidos, nif);
		// ejecutar la logica de negocio
		ProductoDaoCliente dao = Fabrica.fabricar("dao.cliente");
		if (id == null) {
			dao.insertar(cliente);

		} else {
			dao.modificar(cliente);

		}

		// crear modelo para la siguiente vista
		// mostrar la siguiente vista (el sendRedirect utiliza el punto de vista del
		// cliente)
		response.sendRedirect("../clientes");
	}
}