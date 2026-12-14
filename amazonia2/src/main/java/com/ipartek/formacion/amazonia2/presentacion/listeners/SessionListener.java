package com.ipartek.formacion.amazonia2.presentacion.listeners;

import com.ipartek.formacion.amazonia2.modelos.Carrito;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener {

	// le damos un carrito a todo el mundo.
	public void sessionCreated(HttpSessionEvent se) {
		se.getSession().setAttribute("carrito", new Carrito());
	}

}
