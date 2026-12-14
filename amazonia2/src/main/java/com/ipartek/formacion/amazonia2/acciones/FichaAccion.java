package com.ipartek.formacion.amazonia2.acciones;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Accion;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Producto;

public class FichaAccion implements Accion {

	@Override
	public String ejecutar(ControladorFrontalParametros cfp) {
		// Recoger la información de la petición
		// Convertir los datos que lo necesiten
		Long id = cfp.getParametroLong("id");
		Integer cantidad = cfp.getParametroInteger("cantidad", 1);

		// Crear modelos basados en esos datos
		// Ejecutar la lógica de negocio
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		Producto producto = dao.obtenerPorId(id).get();

		// Crear modelo para la siguiente vista
		cfp.modeloSalida().put("producto", producto);
		cfp.modeloSalida().put("cantidad", cantidad);

		// Mostrar la siguiente vista
		return "ficha";
	}

}
