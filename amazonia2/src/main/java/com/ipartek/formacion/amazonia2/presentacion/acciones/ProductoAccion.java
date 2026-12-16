package com.ipartek.formacion.amazonia2.presentacion.acciones;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;

public class ProductoAccion {
	@Ruta("/admin/productos")
	public String mostrar(ControladorFrontalParametros cfp) {
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		cfp.modeloSalida().put("productos", dao.obtenerTodos());
		
		return "admin/productos/index";
	}
	
	@Ruta("/admin/productos/borrar")
	public String borrar(ControladorFrontalParametros cfp) {
//		DaoProducto dao = Fabrica.fabricar("dao.producto");
//		cfp.modeloSalida().put("productos", dao.obtenerTodos());
		
//		Producto producto = (Producto) cfp.sesionEntrada().get("producto");
		
		Long id = cfp.getParametroLong("id");
		
		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			dao.borrar(id);
		}
		
		return "/admin/productos/index";
	}
}
