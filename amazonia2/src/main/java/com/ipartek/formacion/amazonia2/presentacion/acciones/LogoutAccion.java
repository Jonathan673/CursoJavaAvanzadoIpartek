package com.ipartek.formacion.amazonia2.presentacion.acciones;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalServlet;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Ruta;

public class LogoutAccion {
	
	@Ruta("/logout")
	public String logout(ControladorFrontalParametros cfp) {
//		cfp.sesionSalida().put("@logout", null);
		cfp.sesionSalida().put(ControladorFrontalServlet.COMANDO, "logout");
//		return "login";
		return "redirect:/login";
	}
}
