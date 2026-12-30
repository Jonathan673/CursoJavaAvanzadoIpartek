package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJPA;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class DaoUsuarioJpa extends DaoJPA<Usuario> implements DaoUsuario {

	public DaoUsuarioJpa() {
		super(Usuario.class);
	}
//
//	@Override
//	public Optional<Usuario> obtenerPorId(Long id) {
//		return DaoJPA.ejecutarJpa(em -> Optional.ofNullable(em.find(Usuario.class, id)));
//	}
//
//	@Override
//	public Iterable<Usuario> obtenerTodos() {
//		return DaoJPA.ejecutarJpa(
//				em -> em.createQuery("from Usuario", Usuario.class).getResultList());
//	}
//
//	@Override
//	public Usuario insertar(Usuario usuario) {
//		return DaoJPA.ejecutarJpa(em -> {
//			em.persist(usuario);
//			return usuario;
//		});
//	}
//
//	@Override
//	public Usuario modificar(Usuario usuario) {
//		return DaoJPA.ejecutarJpa(em -> {
//			em.merge(usuario);
//			return usuario;
//		});
//	}

	@Override
	public Iterable<Usuario> obtenerPorIdRol(Long idRol) {
		return DaoJPA.ejecutarJpa(em -> em.createQuery("from Usuario u where u.rol.id = :id",Usuario.class)
				.setParameter("id", idRol).getResultList());
	}

//	@Override
//	public void borrar(Long id) {
//		DaoJPA.ejecutarJpa(em -> {
//			em.remove(em.find(Usuario.class,id));
//			return null;
//		});
//	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return DaoJPA.ejecutarJpa(
				em -> Optional.ofNullable(em.createQuery("from Usuario u where u.email = :email", Usuario.class)
						.setParameter("email", email).getSingleResultOrNull()));
	}

}
