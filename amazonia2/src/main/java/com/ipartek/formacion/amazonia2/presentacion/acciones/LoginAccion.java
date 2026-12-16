package com.ipartek.formacion.amazonia2.presentacion.acciones;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoUsuario;
import com.ipartek.formacion.amazonia2.modelos.Usuario;

public class LoginAccion {
	@Ruta("/login")
	public String login(ControladorFrontalParametros cfp) {
		return "login";
	}

	@Ruta(value = "/login", metodo = TipoMetodo.POST)
	public String loginPost(ControladorFrontalParametros cfp) {
		// recoger info
		String email = cfp.getParametro("email");
		String pass = cfp.getParametro("pass");

		// Convertir datos que se necesiten
		// Crear modelos basados en esos datos
		Usuario usuarioForm = new Usuario(null, email, pass);

		// ejecutar la lógica de negocio
		DaoUsuario dao = Fabrica.fabricar("dao.usuario");

		Optional<Usuario> usuarioPorEmail = dao.obtenerPorEmail(usuarioForm.getEmail());

		if (usuarioPorEmail.isPresent() && usuarioPorEmail.get().getPass().equals(usuarioForm.getPass())) {
			// crear modelo para la siguiente vista
			cfp.sesionSalida().put("usuario", usuarioPorEmail.get());
			return "redirect:/admin/productos";
		} else {
			return "redirect:/login";

		}

	}
	
	@Ruta("/logout")
	public String logout(ControladorFrontalParametros cfp) {
		cfp.sesionSalida().put("usuario", null);
//		return "login";
		return "redirect:/";
	}
}
