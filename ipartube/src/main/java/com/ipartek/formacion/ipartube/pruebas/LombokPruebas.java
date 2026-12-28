package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class LombokPruebas {

	public static void main(String[] args) {
		var admin = Rol.builder().nombre("ADMINISTRADOR")
				.descripcion("Este es el administrados mas potente de esta plataforma").build();
		var usuario = Rol.builder().nombre("Usuario").build();
		

		System.out.println(admin);
		System.out.println(usuario);

		var paco = Usuario.builder().nombre("Paco").email("p").password("1234").rol(admin).build();
		var pepe = Usuario.builder().nombre("pepe").email("p").password("1234").rol(usuario).build();
		
		System.out.println(paco);
		System.out.println(pepe);
	}

}
