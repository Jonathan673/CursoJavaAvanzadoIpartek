package com.ipartek.formacion.amazonia2.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.Configuracion;
import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.MapeadorCambio;
import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.MapeadorSelect;
import com.ipartek.formacion.amazonia2.interfaces.DaoUsuario;
import com.ipartek.formacion.amazonia2.modelos.Cliente;
import com.ipartek.formacion.amazonia2.modelos.Usuario;

//source override implement methods
public class UsuarioDaoImplementacion extends JdbcDao<Usuario> implements DaoUsuario {

	private static final MapeadorSelect<Usuario> MAPEADOR_SELECT = rs -> new Usuario(rs.getLong("id"),
			rs.getString("email"), rs.getString("pass"));
	private static final MapeadorCambio<Usuario> MAPEADOR_CAMBIO = p -> new Object[] { p.getEmail(), p.getPass(),
			p.getId() };
	private static final String SQL_SELECT_EMAIL = """
			SELECT
			    u.id AS u_id,
			    u.email AS u_email,
			    u.pass AS u_pass,
			    c.id AS c_id,
			    c.nombre AS c_nombre,
			    c.apellidos AS c_apellidos,
			    c.nif AS c_nif
			FROM
			    usuarios u
			        LEFT JOIN
			    clientes c ON c.id = u.clientes_id
			WHERE
			    email = ?
			""";

	private static final MapeadorSelect<Usuario> MAPEADOR_SELECT_CON_CLIENTE = rs -> {
	
	//@formatter:off
	Cliente cliente = null;
	if(rs.getObject("c_id") != null) {
		
	cliente = new Cliente(
			rs.getLong("c_id"),
			rs.getString("c_nombre"), 
			rs.getString("c_apellidos"),
			rs.getString("c_nif"));
	
	}
	return new Usuario(
			rs.getLong("u_id"),
			rs.getString("u_email"), 
			rs.getString("u_pass"), 
			Optional.ofNullable(cliente)
			);
	//@formatter:off
};
	public UsuarioDaoImplementacion() {
		super(MAPEADOR_SELECT, MAPEADOR_CAMBIO, "usuarios", new String[] { "nombre", "pass" });
	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return Configuracion.JDBC.ejecutarConsultaUno(
//				"SELECT id, email, pass FROM usuarios WHERE email=?", MAPEADOR_SELECT, email);
				SQL_SELECT_EMAIL, MAPEADOR_SELECT_CON_CLIENTE, email);
		
	}
}