package com.ipartek.formacion.amazonia2.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.Configuracion;
import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.MapeadorCambio;
import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.MapeadorSelect;
import com.ipartek.formacion.amazonia2.interfaces.DaoUsuario;
import com.ipartek.formacion.amazonia2.modelos.Usuario;

//source override implement methods
public class UsuarioDaoImplementacion extends JdbcDao<Usuario> implements DaoUsuario {

	private static final MapeadorSelect<Usuario> MAPEADOR_SELECT = rs -> new Usuario(rs.getLong("id"),
			rs.getString("email"), rs.getString("pass"));
	private static final MapeadorCambio<Usuario> MAPEADOR_CAMBIO = p -> new Object[] {
			p.getEmail(), p.getPass(), p.getId() };

	public UsuarioDaoImplementacion() {
		super(MAPEADOR_SELECT,
				MAPEADOR_CAMBIO, "usuarios",
				new String[] { "nombre", "pass" });
	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return Configuracion.JDBC.ejecutarConsultaUno(
				"SELECT id, email, pass FROM usuarios WHERE email=?", MAPEADOR_SELECT, email);
	}
}