package com.ipartek.formacion.oop.accesodatos;

public interface Identificable<T> {
	void setId(T id);
	T getId();
}
