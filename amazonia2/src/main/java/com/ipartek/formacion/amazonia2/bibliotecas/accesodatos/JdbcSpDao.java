package com.ipartek.formacion.amazonia2.bibliotecas.accesodatos;

import java.util.Collections;

import com.ipartek.formacion.amazonia2.bibliotecas.interfaces.DaoInterface;


public class JdbcSpDao<T extends Identificable<Long>> extends JdbcDao<T> implements DaoInterface<T> {

	public JdbcSpDao(MapeadorSelect<T> mapeadorSelect, MapeadorCambio<T> mapeadorCambio,
			String tabla, String... campos) {
		super(mapeadorSelect,mapeadorCambio,tabla, campos);

		sqlSelect = String.format("call %s_obtener_todos()", tabla);

		sqlSelectId = String.format("call %s_obtener_por_id(?)", tabla);

		sqlInsert = String.format("call %s_insertar(%s)", tabla, 
				String.join(",", Collections.nCopies(campos.length, "?")));

		sqlUpdate = String.format("call %s_modificar(%s)", tabla,
				String.join(",", Collections.nCopies(campos.length+1, "?")));

		sqlDelete = String.format("call %s_borrar(?)", tabla);
	}

}
