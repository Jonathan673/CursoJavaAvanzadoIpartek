package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.entidades.Rol;
import com.ipartek.formacion.ipartube.entidades.Usuario;

import jakarta.persistence.Persistence;

public class JpaPruebas {

	public static void main(String[] args) {
//
//		var entityManagerFactory = Persistence.createEntityManagerFactory("com.ipartek.formacion.ipartube.entidades");
//		var entityManager = entityManagerFactory.createEntityManager();
//
//		var transaction = entityManager.getTransaction();
//
//		transaction.begin();//aqui empiezan las operaciones
//		var admin = Rol.builder().nombre("ADMINISTRADOR")
//				.descripcion("Este es el administrados mas potente de esta plataforma").build();
//		var us1 = Rol.builder().nombre("paco").build();
//		var us2 = Rol.builder().nombre("paco2").build();
//		
//		entityManager.persist(admin);
//		entityManager.persist(us1);
//		entityManager.persist(us2);
//		
//		
//		var usuarios = entityManager.createQuery("from Usuario").getResultList();
//		
//		for(var usuario: usuarios) {
//			System.out.println(usuario);
//		}
//		
//		usuarios = entityManager.createQuery("select u from Usuario u join fetch u.rol").getResultList();
//		
//		for (var usuario : usuarios) {
//			System.out.println(usuario);
//		}		
//		
//		
//		transaction.commit();
//		
//		transaction.begin();//aqui empiezan las operaciones
//		var rol = entityManager.find(Rol.class,1L);
////		System.out.println(rol);
//		usuarios = entityManager.createQuery("from Usuario u where u.rol.id = :id").setParameter("id", 1L).getResultList();
//		
////		for(var usuario: rol.getUsuarios()) {
////			System.out.println(usuario);
////		}
//		for(var usuario: usuarios) {
//			System.out.println(usuario);
//		}
//			
//		
//		
//		transaction.commit();
//
//		entityManager.close();
//		entityManagerFactory.close();
//
//	}
		var entityManagerFactory = Persistence
				.createEntityManagerFactory("com.ipartek.formacion.ipartube.entidades");
		var entityManager = entityManagerFactory.createEntityManager();

		var transaction = entityManager.getTransaction();

		transaction.begin();

		var rolAdmin = Rol.builder().nombre("ADMINISTRADOR")
				.descripcion("Administradores de IparTube").build();

		var rolUsuarios = Rol.builder().nombre("USUARIOS").build();

		entityManager.persist(rolAdmin);
		entityManager.persist(rolUsuarios);

		var javier = Usuario.builder().nombre("Paco").email("paco@email.net")
				.password("paco").rol(rolAdmin).build();
		var pepe = Usuario.builder().nombre("Pepe").email("pepe@email.net").password("pepe")
				.rol(Rol.builder().id(2L).build()).build();
		var juan = Usuario.builder().nombre("Juan").email("juan@email.net").password("juan")
				.rol(Rol.builder().id(2L).build()).build();

		entityManager.persist(javier);
		entityManager.persist(pepe);
		entityManager.persist(juan);

		transaction.commit();

		entityManager.close();

		entityManager = entityManagerFactory.createEntityManager();
		transaction = entityManager.getTransaction();

		transaction.begin();

		var roles = entityManager.createQuery("from Rol").getResultList();

		for (var rol : roles) {
			System.out.println(rol);
		}

		transaction.commit();

		entityManager.close();

		entityManager = entityManagerFactory.createEntityManager();
		transaction = entityManager.getTransaction();

		transaction.begin();

		var usuarios = entityManager.createQuery("from Usuario").getResultList();

		for (var usuario : usuarios) {
			System.out.println(usuario);
		}

		usuarios = entityManager.createQuery("select u from Usuario u join fetch u.rol")
				.getResultList();

		for (var usuario : usuarios) {
			System.out.println(usuario);
		}

		transaction.commit();

		entityManager.close();

		entityManager = entityManagerFactory.createEntityManager();
		transaction = entityManager.getTransaction();

		transaction.begin();

		var rol = entityManager.find(Rol.class, 2L);

		usuarios = entityManager.createQuery("from Usuario u where u.rol.id = :id")
				.setParameter("id", 2L).getResultList();

		transaction.commit();

		entityManager.close();

		System.out.println(rol);

		for (var usuario : usuarios) { // rol.getUsuarios()) {
			System.out.println(usuario);
		}

		entityManagerFactory.close();
	}

}
