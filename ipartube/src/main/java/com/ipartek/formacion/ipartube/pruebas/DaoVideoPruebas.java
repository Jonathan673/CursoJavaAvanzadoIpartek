package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoCanal;
import com.ipartek.formacion.ipartube.accesodatos.DaoRol;
import com.ipartek.formacion.ipartube.accesodatos.DaoUsuario;
import com.ipartek.formacion.ipartube.accesodatos.DaoVideo;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;
import com.ipartek.formacion.ipartube.entidades.Video;

public class DaoVideoPruebas {

	public static void main(String[] args) {
		var daoRol = (DaoRol) Fabrica.fabricar("dao.rol");
		var daoUser = (DaoUsuario) Fabrica.fabricar("dao.usuario");
		var daoCanal = (DaoCanal) Fabrica.fabricar("dao.canal");
		var daoVideo = (DaoVideo) Fabrica.fabricar("dao.video");
//creo un rol para la prueba
		daoRol.insertar(Rol.builder().nombre("ADMIN").build());
//Creo a dos usuarios para la prueba
		daoUser.insertar(Usuario.builder().nombre("Paco").email("paco@paco.com").password("1234")
				.rol(Rol.builder().id(1L).build()).build());
		daoUser.insertar(Usuario.builder().nombre("Tus muelas 666").email("a@a.com").password("1234")
				.rol(Rol.builder().id(1L).build()).build());
//creación de dos canales
		daoCanal.insertar(Canal.builder().nombre("PacoGames").descripcion(
				"Canal destinado a la creación de contenido sobre creacción de videojuedos en Unreal Engine 5.6 y unity 6.1")
				.usuario(Usuario.builder().id(1L).build()).build());
		daoCanal.insertar(Canal.builder().nombre("PuesNoSePatataGames").descripcion(
				"Este es un canal bien perrón destinado a lo bizarro (no se, es que se me acababan las cosas que hacer y he empezado a desvariar)")
				.usuario(Usuario.builder().id(2L).build()).build());

// listamos los canales
		Iterable<Canal> canales = daoCanal.obtenerTodos();

		for (Canal canal : canales) {
			System.out.println(canal);
		}

//creación de varios vídeos
		daoVideo.insertar(Video.builder().titulo("Voy a la calle y pasa esto!!!!!!!!!!!!!!!!").descripcion(
				"En el vídeo de hoy salgo a tocar cesped despues de estar 48 horas seguidas jugando al lolillo (sale mal)")
				.url("/tocando-cesped").canal(Canal.builder().id(1L).build()).build());
		daoVideo.insertar(Video.builder().titulo("Mr beast me saluda y me da 1€ por tirarme de un avión hell yeah")
				.descripcion("No me han puesto un BAN de milagro chavaleh").url("/mr-beast-me-saluda")
				.canal(Canal.builder().id(1L).build()).build());
		daoVideo.insertar(Video.builder().titulo("Mostrando mi cara")
				.descripcion("En el vídeo de hoy salgo por primera vez en cámara").url("/tocando-cesped")
				.canal(Canal.builder().id(2L).build()).build());
		daoVideo.insertar(Video.builder().titulo("Epic unboxing de una caja de dudosa procedencia (Sale mal)")
				.descripcion("Chavaleeeehhh hoy he hesho la compra en la deep web").url("/tocando-cesped")
				.canal(Canal.builder().id(2L).build()).build());

// listamos cosas
		System.out.println("LISTADO COMPLETO");
		Iterable<Video> videos = daoVideo.obtenerTodos();

		for (Video video : videos) {
			System.out.println(video);
		}
//probamos el borrado
		System.out.println("BORRADO");
		daoVideo.borrar(2L);
		for (Video video : daoVideo.obtenerTodos()) {
			System.out.println(video);
		}
		//// Probamos la modificación (es así pero hay que rellenar los datos)
		System.out.println("MODIFICACIÓN");
		daoVideo.modificar(Video.builder().titulo(
				"Prueba Modificado   esto ya esta modificado.")
				.build());
		//// buscamos un video concreto
		System.out.println("BÚSQUEDA INDIVIDUAL");
		System.out.println(daoVideo.obtenerPorId(1L));
	}

}
