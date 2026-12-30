package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoCanal;
import com.ipartek.formacion.ipartube.accesodatos.DaoRol;
import com.ipartek.formacion.ipartube.accesodatos.DaoVideo;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.entidades.Video;
import com.ipartek.formacion.ipartube.logicanegocio.AnonimoNegocio;

public class AnonimoNegocioPrueba {
	public static void main(String[] args) {
		var daoRol = (DaoRol) Fabrica.fabricar("dao.rol");
		var daoVideo = (DaoVideo) Fabrica.fabricar("dao.video");
		var daoCanal = (DaoCanal) Fabrica.fabricar("dao.canal");
		var negocio = (AnonimoNegocio) Fabrica.fabricar("negocio.anonimo");

		daoRol.insertar(Rol.builder().nombre("ADMIN").build());

		var paco = negocio.registrarUsuario(Usuario.builder().nombre("Javier").email("javier@email.net")
				.password("javier").rol(Rol.builder().id(1L).build()).build());

		System.out.println(
				negocio.iniciarSesion(Usuario.builder().email("javier@email.net").password("asdfasdf").build()));

		System.out
				.println(negocio.iniciarSesion(Usuario.builder().email("javier@email.net").password("javier").build()));

		var general = daoCanal.insertar(Canal.builder().nombre("canal").usuario(paco).build());
		var treasure = daoVideo.insertar(Video.builder().titulo("aaaaa").descripcion("descripción")
				.url("https://www.youtube.com").canal(general).build());
		var nose = daoVideo.insertar(Video.builder().titulo("aaagfaaa").descripcion("descripción")
				.url("https://www.youtube.com/embed/Q2FzZSBD5LE").canal(general).build());
		
		//me salian warnings y me estaban danto toc
		System.out.println(treasure);
		System.out.println(nose);
		
		
		for(Video video:daoVideo.obtenerTodos()) {
			System.out.println(video);
		}

	}
}
