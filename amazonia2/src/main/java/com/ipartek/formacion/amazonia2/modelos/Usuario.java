package com.ipartek.formacion.amazonia2.modelos;

import java.util.Objects;
import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.Identificable;

public class Usuario implements Identificable<Long> {
	private Long id;
	private String email;
	private String pass;

	private Optional<Cliente> cliente = Optional.empty();

	public Usuario(Long id, String email, String pass, Optional<Cliente> cliente) {
		super();
		this.id = id;
		this.email = email;
		this.pass = pass;
		this.cliente = cliente;
	}

	public Usuario(Long id, String email, String pass) {
		this(id, email, pass, Optional.empty());
	}

//	public Usuario() {
//
//	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}

	public Optional<Cliente> getCliente() {
		return cliente;
	}

	public void setCliente(Optional<Cliente> cliente) {
		this.cliente = cliente;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cliente, email, id, pass);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(cliente, other.cliente) && Objects.equals(email, other.email)
				&& Objects.equals(id, other.id) && Objects.equals(pass, other.pass);
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", email=" + email + ", pass=" + pass + ", cliente=" + cliente + "]";
	}

}
