package com.ipartek.formacion.amazonia2.interfaces;

import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.interfaces.DaoInterface;
import com.ipartek.formacion.amazonia2.modelos.Factura;

public interface DaoFactura extends DaoInterface<Factura>{
	Optional<String> ultimoNumeroFacturaDeEsteAnio();
	Factura crearFactura(Long idCliente);
	Factura insertarLineas(Factura factura);
}
