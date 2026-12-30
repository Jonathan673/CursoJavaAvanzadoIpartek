package com.ipartek.formacion.ipartube.accesodatos;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJPA;
import com.ipartek.formacion.ipartube.entidades.Canal;

public class DaoCanalJpa extends DaoJPA<Canal> implements DaoCanal {

	public DaoCanalJpa() {
		super(Canal.class);
		// TODO Auto-generated constructor stub
	}
//
//	@Override
//	public Optional<Canal> obtenerPorId(Long id) {
//		return DaoJPA.ejecutarJpa(em -> Optional.ofNullable(em.find(Canal.class, id)));
//	}
//
//	@Override
//	public Iterable<Canal> obtenerTodos() {
//		return DaoJPA.ejecutarJpa(em -> em.createQuery("from Canal", Canal.class).getResultList());
//	}
//
//	@Override
//	public Canal insertar(Canal canal) {
//		return DaoJPA.ejecutarJpa(em -> {
//			em.persist(canal);
//			return canal;
//		});
//	}
//
//	@Override
//	public Canal modificar(Canal canal) {
//		return DaoJPA.ejecutarJpa(em -> {
//			em.merge(canal);
//			return canal;
//		});
//	}
//
//	@Override
//	public void borrar(Long id) {
//		DaoJPA.ejecutarJpa(em -> {
//			em.remove(em.find(Canal.class, id));
//			return null;
//		});
//	}

}
