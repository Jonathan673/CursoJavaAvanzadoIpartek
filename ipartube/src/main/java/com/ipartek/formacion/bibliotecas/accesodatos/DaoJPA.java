package com.ipartek.formacion.bibliotecas.accesodatos;

import java.util.Optional;
import java.util.function.Function;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DaoJPA<T> implements DaoInterface<T> {
	private static final EntityManagerFactory EMF = Persistence
			.createEntityManagerFactory("com.ipartek.formacion.bibliotecas.accesodatos");

	// con @requiredargsconstructor nos da el constructor de class (nos lo da con
	// los campor final), si no, habria que crearlo
	private final Class<T> tipo;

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

			return resultado;// return especifico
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

	@Override
	public Optional<T> obtenerPorId(Long id) {
		return DaoJPA.ejecutarJpa(em -> Optional.ofNullable(em.find(tipo, id)));
	}

	@Override
	public Iterable<T> obtenerTodos() {
		return DaoJPA.ejecutarJpa(em -> em.createQuery("from " + tipo.getSimpleName(), tipo).getResultList());
	}

	@Override
	public T insertar(T objeto) {
		return DaoJPA.ejecutarJpa(em -> {
			em.persist(objeto);
			return objeto;
		});
	}

	@Override
	public T modificar(T objeto) {
		return DaoJPA.ejecutarJpa(em -> {
			em.merge(objeto);
			return objeto;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJPA.ejecutarJpa(em -> {
			em.remove(em.find(tipo, id));
			return null;
		});
	}

}
