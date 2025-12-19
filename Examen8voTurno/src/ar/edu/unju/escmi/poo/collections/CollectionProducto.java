package ar.edu.unju.escmi.poo.collections;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unju.escmi.poo.dominio.Producto;

public abstract class CollectionProducto {
	
	public static List<Producto> productos;
	
	public static void precargarProductos() {
		if(productos == null) {
			productos = new ArrayList<Producto>();
			productos.add(new Producto(1,"Smart Led TV 55 pulgadas",734999));
			productos.add(new Producto(2,"Smart Led TV 43 pulgadas",439999));
			productos.add(new Producto(3,"Aire acondicionado Split TCL",1099999));
			productos.add(new Producto(4,"Lavarropas Automático Drean",145700));
			productos.add(new Producto(5,"Lavarropas Automático LG",1000000));
			productos.add(new Producto(6,"Pava eléctrica",31249));
			productos.add(new Producto(7,"Licuadora Electrolux",48439));
			productos.add(new Producto(8,"Batidora de mano Atma",24500));
			productos.add(new Producto(9,"Tostadora TR2000",12500));
			productos.add(new Producto(10,"Cafetera Atma",13000));
		}
	}
	
	public static Producto buscarProducto(int codigo) {
		Producto prodEncontrado = null;
		for(Producto prod: productos) {
			if(prod.getCodigo() == codigo) {
				prodEncontrado = prod;
			}
		}
		return prodEncontrado;
	}
	
	 public static void mostrarTodosLosProductos() {
	        System.out.println("Lista de productos:");
	        if(productos != null) {
	            for(Producto prod : productos) {
	                System.out.println(prod);
	            }
	        } else {
	            System.out.println("No hay productos cargados.");
	        }
	    }
	
	

}
