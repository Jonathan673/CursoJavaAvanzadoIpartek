package com.formacion.bibliotecas.fabrica;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import com.formacion.bibliotecas.exceptions.FabricaException;

public class Fabrica {

	private static final Map<String, Object> objetos = new HashMap<>();
	private static final Properties props = new Properties();
	static {
		try (var input = Thread.currentThread().getContextClassLoader().getResourceAsStream("app.properties")) {

			if (input == null) {
				throw new FabricaException("No se encuentra app.properties en el proyecto");
			}

			props.load(input);

		} catch (IOException e) {
			throw new FabricaException("Error al leer el fichero de configuración", e);
		}
	}
//	static {
//		try {
//			props.load(Fabrica.class.getClassLoader().getResourceAsStream("app.properties"));
//		} catch (IOException e) {
//			throw new FabricaException("Error al leer el fichero de configuración", e);
//		}
//		
//	}

	@SuppressWarnings("unchecked")
	public static <T> T fabricar(String identificador) {
		try {
			if (objetos.containsKey(identificador)) {
				return (T) objetos.get(identificador);
			}

			String nombreClase = props.getProperty(identificador);
//			Class<T> clase = (Class<T>) Class.forName(nombreClase);

			if (nombreClase == null || nombreClase.isBlank()) {
				throw new FabricaException("No existe la configuración para: " + identificador);
			}
			//
			Class<T> clase = (Class<T>) Class.forName(nombreClase);

			Constructor<T> constructor = clase.getDeclaredConstructor();

			T objeto = constructor.newInstance();

			objetos.put(identificador, objeto);

			return objeto;
		} catch (ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException
				| IllegalArgumentException | InvocationTargetException e) {
			throw new FabricaException("No se ha podido crear el objeto " + identificador, e);
		}
	}
}
//verion anterior
//public class Fabrica {
//	
//	public static Object fabricar(String clave) {
//		
//		String clase = PROPS.getProperty(clave);
//		
//		
//		try {
//			return Class.forName(clase).getDeclaredConstructor().newInstance();
//			
//		} catch (Exception e) {
//			throw new RuntimeException("Error al fabricar objeto: " + clave, e);
//		}
//	}
//	
//	
//}
