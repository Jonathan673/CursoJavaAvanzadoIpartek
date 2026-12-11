package com.ipartek.formacion.amazonia2.interfaces;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.interfaces.DaoInterface;
import com.ipartek.formacion.amazonia2.modelos.Usuario;

public interface DaoUsuario extends DaoInterface<Usuario> {
	Optional<Usuario> obtenerPorEmail(String email);
}
