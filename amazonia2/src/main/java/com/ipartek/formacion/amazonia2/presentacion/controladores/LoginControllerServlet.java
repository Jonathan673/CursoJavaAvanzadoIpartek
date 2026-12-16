package com.ipartek.formacion.amazonia2.presentacion.controladores;

import java.io.IOException;
import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoUsuario;
import com.ipartek.formacion.amazonia2.modelos.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/login")
public class LoginControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// recoger info
		String email = request.getParameter("email");
		String pass = request.getParameter("pass");

		Usuario usuarioForm = new Usuario(null, email, pass);

		DaoUsuario dao = Fabrica.fabricar("dao.usuario");
		Optional<Usuario> usuarioPorEmail = dao.obtenerPorEmail(usuarioForm.getEmail());
		if (usuarioPorEmail.isPresent() && usuarioPorEmail.get().getPass().equals(usuarioForm.getPass())) {
			request.getSession().setAttribute("usuario", usuarioPorEmail.get());
			
			response.sendRedirect(request.getContextPath() + "/admin/productos");
		} else {
			response.sendRedirect(request.getContextPath() + "/login");

		}

//		request.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(request, response);
	}

}
