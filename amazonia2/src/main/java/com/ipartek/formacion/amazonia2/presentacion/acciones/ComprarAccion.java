package com.ipartek.formacion.amazonia2.presentacion.acciones;

import java.time.LocalDate;
import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoFactura;
import com.ipartek.formacion.amazonia2.modelos.Carrito;
import com.ipartek.formacion.amazonia2.modelos.Cliente;
import com.ipartek.formacion.amazonia2.modelos.Factura;
import com.ipartek.formacion.amazonia2.modelos.Usuario;

public class ComprarAccion {
	@Ruta("/comprar")
	public String comprar(ControladorFrontalParametros cfp) {
		Usuario usuario = (Usuario) cfp.sesionEntrada().get("usuario");
		if (usuario == null) {
			return "redirect:/login";
		}

		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Optional<Cliente> cliente = usuario.getCliente();

		if (cliente.isEmpty()) {
			return "redirect:/";
		}

//		Factura factura = new Factura(null, "2026-0004", LocalDate.now(), cliente.get());
		DaoFactura dao = Fabrica.fabricar("dao.factura");
//comentado por un procedimiento almacenado
//		Optional<String> numeroUltimo = dao.ultimoNumeroFacturaDeEsteAnio();
//
//		LocalDate hoy = LocalDate.now();
//
//		int anio;
//		int numeroNuevo;
//
//		if (numeroUltimo.isPresent()) {
//			String[] partes = numeroUltimo.get().split("-");
//
//			String sAnio = partes[0];
//			String sNumero = partes[1];
//
//			anio = Integer.parseInt(sAnio);
//			int numero = Integer.parseInt(sNumero);
//
//			numeroNuevo = numero + 1;
//		} else {
//			anio = hoy.getYear();
//			numeroNuevo = 1;
//		}
//
//		String numeroFactura = String.format("%d-%04d", anio, numeroNuevo);
//
//		Factura factura = new Factura(null, numeroFactura, hoy, cliente.get());
//comentado por un procedimiento almacenado
		Factura factura = dao.crearFactura(cliente.get().getId());
		
		for (Carrito.Linea linea : carrito.getLineas()) {
			factura.getLineas().add(new Factura.Linea(linea.getProducto(), linea.getCantidad()));
		}

//		DaoFactura dao = Fabrica.fabricar("dao.factura");
//		Factura facturaInsertada = dao.insertar(factura);
		Factura facturaInsertada = dao.insertarLineas(factura);

		return "redirect:/factura?id=" + facturaInsertada.getId();
//		return "redirect:/factura";
//		return "redirect:/";
	}

	@Ruta("/factura")
	public String factura(ControladorFrontalParametros cfp) {
		Long id = cfp.getParametroLong("id");
		DaoFactura dao = Fabrica.fabricar("dao.factura");
		Optional<Factura> factura = dao.obtenerPorId(id);

		cfp.modeloSalida().put("factura", factura.get());

		return "factura";
	}
}
