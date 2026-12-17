package com.ipartek.formacion.amazonia2.accesodatos;

import static com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.Configuracion.JDBC;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.interfaces.DaoFactura;
import com.ipartek.formacion.amazonia2.modelos.Factura;
import com.ipartek.formacion.amazonia2.modelos.Factura.Linea;

public class FacturaDaoImplementation implements DaoFactura {

	@Override
	public Optional<Factura> obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return DaoFactura.super.obtenerPorId(id);
	}

	@Override
	public Factura insertar(Factura factura) {
		Optional<Long> id = JDBC.ejecutarCambio("INSERT INTO facturas (numero, fecha, clientes_id) VALUES (?,?,?)",
				factura.getNumero(), factura.getFecha(), factura.getCliente().getId());

		factura.setId(id.get());

		for (Linea linea : factura.getLineas()) {
			JDBC.ejecutarCambio(
					"INSERT INTO facturas_tiene_productos (facturas_id, productos_id, cantidad) VALUES (?,?,?)",
					factura.getId(), linea.getProducto().getId(), linea.getCantidad());
		}

		return factura;
	}

}
