package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.accesodatos.DaoRolJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;

public class DaoRolPruebas {

	public static void main(String[] args) {
		var dao = new DaoRolJpa();
//		DaoRol dao = new DaoRolJPA();
		
		var administradores = dao.insertar(Rol.builder().nombre("administradores").build());
		var visitas = dao.insertar(Rol.builder().nombre("visitas").build());
		var usuarios = dao.insertar(Rol.builder().nombre("usuarios").build());
		
		System.out.printf("%s, %s, %s\n", administradores, usuarios, visitas);
		
		for(var rol: dao.obtenerTodos()) {
			System.out.println(rol);
		}
		dao.modificar(Rol.builder().id(2L).nombre("Visitas").descripcion("Visitas del sitio").build());
		System.out.println(dao.obtenerPorId(2L));
		
		dao.borrar(2L);
		for(var rol: dao.obtenerTodos()) {
			System.out.println(rol);
		}
	}

}
