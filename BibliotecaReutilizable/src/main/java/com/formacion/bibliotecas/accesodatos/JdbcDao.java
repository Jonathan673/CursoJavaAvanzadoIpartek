package com.formacion.bibliotecas.accesodatos;

import static com.formacion.bibliotecas.accesodatos.Configuracion.JDBC;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;
import java.util.stream.Stream;

import com.formacion.bibliotecas.interfaces.DaoInterface;

public class JdbcDao<T extends Identificable<Long>> implements DaoInterface<T> {
	private final MapeadorSelect<T> mapeadorSelect;
	private final MapeadorCambio<T> mapeadorCambio;

	private final String sqlSelect;
	private final String sqlSelectId;
	private final String sqlInsert;
	private final String sqlUpdate;
	private final String sqlDelete;

	public JdbcDao(MapeadorSelect<T> mapeadorSelect, MapeadorCambio<T> mapeadorCambio, String tabla, String... campos) {

		this(mapeadorSelect, mapeadorCambio, tabla, campos, "id",
				String.format("SELECT id, %s FROM %s", String.join(", ", campos), tabla));
	}

	public JdbcDao(MapeadorSelect<T> mapeadorSelect, MapeadorCambio<T> mapeadorCambio, String tabla, String[] campos,
			String campoId, String sqlSelectPersonalizado) {

		this.mapeadorSelect = mapeadorSelect;
		this.mapeadorCambio = mapeadorCambio;

		sqlSelect = sqlSelectPersonalizado;

		sqlSelectId = sqlSelectPersonalizado + " WHERE " + campoId + "=?";

		sqlInsert = String.format("""
				INSERT INTO %s (%s)
				VALUES (%s)
				""", tabla, String.join(", ", campos), String.join(",", Collections.nCopies(campos.length, "?")));

		sqlUpdate = String.format("""
				UPDATE %s
				SET %s
				WHERE %s=?
				""", tabla, String.join(",", Stream.of(campos).map(campo -> campo + "=?").toList()), campoId);

		sqlDelete = String.format("DELETE FROM %s WHERE %s=?", tabla, campoId);
	}

	@Override
	public Iterable<T> obtenerTodos() {
		return JDBC.ejecutarConsulta(sqlSelect, mapeadorSelect);
	}

	@Override
	public Optional<T> obtenerPorId(Long id) {
		return JDBC.ejecutarConsultaUno(sqlSelectId, mapeadorSelect, id);
	}

	@Override
	public T insertar(T objeto) {
		Object[] camposOriginales = mapeadorCambio.mapear(objeto);
		Object[] campos = Arrays.copyOf(camposOriginales, camposOriginales.length - 1);

		objeto.setId(JDBC.ejecutarCambio(sqlInsert, campos).get());

		return objeto;
	}

	@Override
	public T modificar(T objeto) {
		JDBC.ejecutarCambio(sqlUpdate, mapeadorCambio.mapear(objeto));

		return objeto;
	}

	@Override
	public void borrar(Long id) {
		JDBC.ejecutarCambio(sqlDelete, id);
	}

}
