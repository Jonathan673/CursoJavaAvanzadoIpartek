package com.ipartek.formacion.oop.accesodatos;

import com.ipartek.formacion.oop.interfaces.ProductoInterfaceProfesor;
import com.ipartek.formacion.oop.pojos.Producto;

//source override implement methods
public class ProductoDaoProfesor extends JdbcDao<Producto> implements ProductoInterfaceProfesor {


public ProductoDaoProfesor() {
	super(rs -> new Producto(rs.getLong("id"), rs.getString("nombre"),
			rs.getBigDecimal("precio")),
			p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() },
			"productos", new String[] { "nombre", "precio" });
}
}