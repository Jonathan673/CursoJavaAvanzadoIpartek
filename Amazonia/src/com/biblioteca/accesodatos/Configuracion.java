package com.biblioteca.accesodatos;

import java.io.IOException;
import java.util.Properties;

import com.biblioteca.excepciones.AccesoDatosException;

public class Configuracion {
	private static final String PASS;
	private static final String USER;
	private static final String URL;

	static final JDBCHelper JDBC;
	

	public static final Properties PROPS = new Properties();

	static {
		try {
			PROPS.load(Configuracion.class.getClassLoader().getResourceAsStream("oop.properties"));
			URL = PROPS.getProperty("dao.url");
			USER = PROPS.getProperty("dao.user");
			PASS = PROPS.getProperty("dao.pass");
			
			JDBC = new JDBCHelper(URL, USER, PASS);
	
			
		} catch (IOException e) {
			throw new AccesoDatosException("Error al leer el fichero de configuración", e);
		}
		
	}
	
}
