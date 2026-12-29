package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.ipartube.accesodatos.DaoCanal;
import com.ipartek.formacion.ipartube.accesodatos.DaoRol;
import com.ipartek.formacion.ipartube.accesodatos.DaoUsuario;
import com.ipartek.formacion.ipartube.entidades.Canal;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class DaoCanalPruebas {

	public static void main(String[] args) {
		var daoRol = (DaoRol) Fabrica.fabricar("dao.rol");
		var daoUser = (DaoUsuario) Fabrica.fabricar("dao.usuario");
		var daoCanal = (DaoCanal) Fabrica.fabricar("dao.canal");

		
		daoRol.insertar(Rol.builder().nombre("ADMIN").build());

		daoUser.insertar(Usuario.builder().nombre("Paco").email("paco@paco.com").password("1234")
				.rol(Rol.builder().id(1L).build()).build());

		daoCanal.insertar(Canal.builder().nombre("PacoGames").descripcion(
				"Canal destinado a la creación de contenido sobre creacción de videojuedos en Unreal Engine 5.6 y unity 6.1")
				.usuario(Usuario.builder().id(1L).build()).build());
		daoCanal.insertar(Canal.builder().nombre("PacaGames").descripcion(
				"Canal destinado a la creación de contenido sobre creacción de videojuedos en Unreal Engine 5.6 y unity 6.1")
				.usuario(Usuario.builder().id(1L).build()).build());
		daoCanal.insertar(Canal.builder().nombre("PuesNoSePatataGames").descripcion(
				"Canal destinado a la creación de contenido sobre creacción de videojuedos en Unreal Engine 5.6 y unity 6.1")
				.usuario(Usuario.builder().id(1L).build()).build());

		Iterable<Canal> canales = daoCanal.obtenerTodos();

		for (Canal canal : canales) {
			System.out.println(canal);
		}
	
	}

}
