package com.ipartek.formacion.amazonia2.presentacion.filtros;

import java.io.IOException;

import com.ipartek.formacion.amazonia2.modelos.Usuario;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebFilter("/cf/admin/*")
public class AdminControladorFrontalFilter extends HttpFilter implements Filter {

	private static final long serialVersionUID = 6954078559734458758L;

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpSession session = request.getSession();
		Usuario usuario = (Usuario) session.getAttribute("usuario");
		
		if(usuario == null) {
			response.sendRedirect(request.getContextPath() + "/cf/login");
			return;
		}
		chain.doFilter(request, response);
	}


}
