package com.formacion.bibliotecas.accesodatos;

public interface Identificable<T> {
	void setId(T id);
	T getId();
}
