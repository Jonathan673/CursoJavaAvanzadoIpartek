package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosException;
import com.ipartek.formacion.bibliotecas.accesodatos.DaoJPA;
import com.ipartek.formacion.ipartube.entidades.Rol;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DaoRolJpa implements DaoRol {
//	private static final EntityManagerFactory EMF = Persistence
//			.createEntityManagerFactory("com.ipartek.formacion.ipartube.entidades");

	@Override
	public Optional<Rol> obtenerPorId(Long id) {
		return DaoJPA.ejecutarJpa(em -> {
			var rol = Optional.ofNullable(em.find(Rol.class,id));
			rol.ifPresent(r -> r.getUsuarios().size());
			return rol;
		});
	}

	@Override
	public Iterable<Rol> obtenerTodos() {
		return DaoJPA.ejecutarJpa(em -> em.createQuery("from Rol", Rol.class).getResultList());
	}

	@Override
	public Rol insertar(Rol rol) {
		return DaoJPA.ejecutarJpa(em -> {
			em.persist(rol);
			return rol;
		});

	}

	@Override
	public Rol modificar(Rol rol) {
		return DaoJPA.ejecutarJpa(em -> {
			em.merge(rol);
			return rol;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJPA.ejecutarJpa(em -> {
			em.remove(em.find(Rol.class, id));
			return null;
		});
	}

}
