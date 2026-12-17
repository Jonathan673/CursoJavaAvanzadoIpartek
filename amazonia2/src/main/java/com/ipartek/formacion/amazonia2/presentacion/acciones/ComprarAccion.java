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
		Carrito carrito = (Carrito) cfp.sesionEntrada().get("carrito");

		Optional<Cliente> cliente = usuario.getCliente();

		Factura factura = new Factura(null, "2026-0001", LocalDate.now(), new Cliente(1L, null, null, null));// cliente.get());

		for (Carrito.Linea linea : carrito.getLineas()) {
			factura.getLineas().add(new Factura.Linea(linea.getProducto(), linea.getCantidad()));
		}

//		factura.getLineas().add(new Factura.Linea(null, null));

		DaoFactura dao = Fabrica.fabricar("dao.factura");
		Factura facturaInsertada = dao.insertar(factura);
//		Factura facturaInsertada = dao.insertar("id");

//		return "redirect:/factura?id=" + facturaInsertada.getId();
//		return "redirect:/factura";
		return "redirect:/";
	}

	@Ruta("/factura")
	public String factura(ControladorFrontalParametros cfp) {
//		Long id = cfp.getParametroLong("id");
//		DaoFactura dao = Fabrica.fabricar("dao.factura");
//		Factura factura = dao.obtenerPorId(id);
//		
//		cfp.modeloSalida().put("factura", factura);

		return "factura";
	}
}
