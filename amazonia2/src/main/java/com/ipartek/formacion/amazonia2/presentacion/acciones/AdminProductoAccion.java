package com.ipartek.formacion.amazonia2.presentacion.acciones;

import java.math.BigDecimal;
import java.util.Optional;

import com.ipartek.formacion.amazonia2.bibliotecas.controladores.ControladorFrontalParametros;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.Ruta;
import com.ipartek.formacion.amazonia2.bibliotecas.controladores.TipoMetodo;
import com.ipartek.formacion.amazonia2.bibliotecas.fabrica.Fabrica;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Producto;

public class AdminProductoAccion {
	@Ruta("/admin/productos")
	public String mostrar(ControladorFrontalParametros cfp) {
		DaoProducto dao = Fabrica.fabricar("dao.producto");
//		cfp.modeloSalida().put("productos", dao.obtenerTodos());
		Iterable<Producto> productos = dao.obtenerTodos();
		
		cfp.modeloSalida().put("productos", productos);
		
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
		
		return "redirect:/admin/productos";
//		return "redirect:/admin/productos/index";
	}
	@Ruta("/admin/productos/formulario")
	public String formulario(ControladorFrontalParametros cfp) {
		
		Long id = cfp.getParametroLong("id");
		if (id != null) {
			DaoProducto dao = Fabrica.fabricar("dao.producto");
			Optional<Producto>producto=dao.obtenerPorId(id);
			cfp.modeloSalida().put("producto", producto.get());
		}
		
		return "/admin/productos/formulario";
//		return "redirect:/admin/productos/index";
	}
	@Ruta(value="/admin/productos/formulario", metodo = TipoMetodo.POST)
	public String formularioPost(ControladorFrontalParametros cfp) {
		
		Long id = cfp.getParametroLong("id");
		String nombre = cfp.getParametro("nombre");
		BigDecimal precio = cfp.getParametroBigDecimal("precio");
		
		Producto producto = new Producto(id,nombre, precio);
		
		
		DaoProducto dao = Fabrica.fabricar("dao.producto");
		if (id != null) {
			dao.modificar(producto);
		}else {
			dao.insertar(producto);			
		}
		
		return "redirect:/admin/productos";
//		return "redirect:/admin/productos/index";
	}
}
