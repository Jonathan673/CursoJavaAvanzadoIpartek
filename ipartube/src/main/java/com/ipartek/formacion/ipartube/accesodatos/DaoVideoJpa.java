package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJPA;
import com.ipartek.formacion.ipartube.entidades.Video;

public class DaoVideoJpa extends DaoJPA<Video> implements DaoVideo {

	public DaoVideoJpa() {
		super(Video.class);
		// TODO Auto-generated constructor stub
	}
//
//	@Override
//	public Optional<Video> obtenerPorId(Long id) {
//		return DaoJPA.ejecutarJpa(em -> Optional.ofNullable(em.find(Video.class, id)));
//	}
//
//	@Override
//	public Iterable<Video> obtenerTodos() {
//		return DaoJPA.ejecutarJpa(em -> em.createQuery("from Video", Video.class).getResultList());
//	}
//
//	@Override
//	public Video insertar(Video video) {
//		return DaoJPA.ejecutarJpa(em -> {
//			em.persist(video);
//			return video;
//		});
//	}
//
//	@Override
//	public Video modificar(Video video) {
//		return DaoJPA.ejecutarJpa(em -> {
//			em.merge(video);
//			return video;
//		});
//	}
//
//	@Override
//	public void borrar(Long id) {
//		DaoJPA.ejecutarJpa(em -> {
//			em.remove(em.find(Video.class, id));
//			return null;
//		});
//	}

}
