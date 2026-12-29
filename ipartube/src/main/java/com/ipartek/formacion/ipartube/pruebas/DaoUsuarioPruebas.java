package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.accesodatos.DaoRolJpa;
import com.ipartek.formacion.ipartube.accesodatos.DaoUsuarioJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class DaoUsuarioPruebas {

	public static void main(String[] args) {
		var daoUsuario = new DaoUsuarioJpa();
		var daoRol = new DaoRolJpa();

		var admin = daoRol.insertar(Rol.builder().nombre("ADMIN").build());
		var user = daoRol.insertar(Rol.builder().nombre("user").build());
		var dev = daoRol.insertar(Rol.builder().nombre("dev").build());
		
		var paco = daoUsuario.insertar(Usuario.builder().nombre("paco").email("a@a")
				.password("a").rol(admin).build());
		var paca = daoUsuario.insertar(Usuario.builder().nombre("paca").email("e@a")
				.password("a").rol(user).build());
		var pepe = daoUsuario.insertar(Usuario.builder().nombre("pepe").email("i@a")
				.password("a").rol(dev).build());
		
		System.out.println(paco);
		System.out.println(paca);
		System.out.println(pepe);
		
		Iterable<Usuario> usuarios = daoUsuario.obtenerTodos();
		
		System.out.println("LISTADO");
		
		for(var usuario: usuarios) {
			System.out.println(usuario);
		}
		
		var usuariosRol = daoRol.obtenerPorId(1L).get();
		
		System.out.println(usuariosRol.getUsuarios());
		
		System.out.println(daoUsuario.obtenerPorIdRol(2L));
	}

}
