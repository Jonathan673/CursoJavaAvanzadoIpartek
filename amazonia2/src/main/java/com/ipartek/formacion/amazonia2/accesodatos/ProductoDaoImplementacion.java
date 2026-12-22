package com.ipartek.formacion.amazonia2.accesodatos;

import com.ipartek.formacion.amazonia2.bibliotecas.accesodatos.JdbcDao;
import com.ipartek.formacion.amazonia2.interfaces.DaoProducto;
import com.ipartek.formacion.amazonia2.modelos.Producto;

//source override implement methods
//en este usamos procedimientos almacenados.
//public class ProductoDaoImplementacion extends JdbcSpDao<Producto> implements DaoProducto {
//
//	public ProductoDaoImplementacion() {
//		super(rs -> new Producto(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio")),
//				p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() }, "productos",
//				 "nombre", "precio" );
//	}
//}
	public class ProductoDaoImplementacion extends JdbcDao<Producto> implements DaoProducto {
		
		public ProductoDaoImplementacion() {
			super(rs -> new Producto(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("precio")),
					p -> new Object[] { p.getNombre(), p.getPrecio(), p.getId() }, "productos",
					new String[] { "nombre", "precio" });
		}
	}