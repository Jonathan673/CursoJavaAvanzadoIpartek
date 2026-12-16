package com.ipartek.formacion.amazonia2.presentacion.acciones;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Carrito;
import com.ipartek.formacion.amazonia2.modelos.Producto;

public class CarritoAccion {

	@Ruta("/carrito")
	public String carrito(ControladorFrontalParametros cfp) {
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);
//		String op = cfp.getParametro("op");

//		if (op != null) {
//			switch (op) {
		//// case "eliminar" -> carrito.quitarLinea();
//			case "vaciar" -> cfp.sesionSalida().put("carrito", new Carrito());
//			}
//		}
		if (id != null && cantidad != null) {
			carrito.setCantidad(id, cantidad);
		}

		return "carrito";
	}

	@Ruta("/carrito/agregar")
	public String agregar(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición

		// Convertir los datos que lo necesiten
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");
		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Optional<Producto> producto = dao.obtenerPorId(id);

		// Crear modelo para la siguiente vista
		carrito.agregarLinea(producto.get(), cantidad);

		// Mostrar la siguiente vista
		return "redirect:/carrito";
	}

	@Ruta("/carrito/borrar")
	public String borrar(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición

		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		// Convertir los datos que lo necesiten
		Long id = cfp.getParametroLong("id");

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Optional<Producto> producto = dao.obtenerPorId(id);

			carrito.quitarLinea(producto.get());
		}

		// Mostrar la siguiente vista
		return "redirect:/carrito";

	}

	@Ruta("/carrito/vaciar")
	public String vaciar(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");
		// Convertir los datos que lo necesiten
		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		if (carrito != null) {
			carrito.vaciarCarrito();
		}
		// Mostrar la siguiente vista
		return "redirect:/carrito";
	}

}
