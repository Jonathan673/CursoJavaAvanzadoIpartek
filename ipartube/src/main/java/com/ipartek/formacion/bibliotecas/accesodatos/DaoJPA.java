package com.ipartek.formacion.bibliotecas.accesodatos;

import java.util.function.Function;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DaoJPA {
	private static final EntityManagerFactory EMF = Persistence
			.createEntityManagerFactory("com.ipartek.formacion.bibliotecas.accesodatos");
	
	
	public static <T> T ejecutarJpa(Function<EntityManager, T> funcion) {
		// creamos el entitymanager, usamos gettransaction y despues hacemos un begin,
		// hacemos las operaciones y con commit las ejecutamos. por ultimo devolvemos en
		// el return lo que sea necesario, siempre y cuando sea necesario
		EntityManager em = null;
		EntityTransaction t = null;
		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();
			
			var resultado = funcion.apply(em);

			t.commit();

			return resultado;//return especifico
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}
			throw new AccesoDatosException("No se ha podido hacer la operación JPA en" + funcion, e);
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}
}
