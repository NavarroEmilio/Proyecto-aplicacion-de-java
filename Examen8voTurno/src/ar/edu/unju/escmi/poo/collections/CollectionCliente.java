package ar.edu.unju.escmi.poo.collections;

import java.util.ArrayList;

import java.util.List;

import ar.edu.unju.escmi.poo.dominio.Cliente;
import ar.edu.unju.escmi.poo.dominio.ClienteMayorista;
import ar.edu.unju.escmi.poo.dominio.ClienteMinorista;
public abstract class CollectionCliente {
	
	public static List<Cliente> clientes;
	
	
	public static void agregarCliente(Cliente cliente) {
		if(clientes == null) {
			clientes = new ArrayList<Cliente>();
		}
		clientes.add(cliente);
	}
	
	 public static Cliente buscarCliente(int codigo) {
	        if (clientes != null) {
	            for (Cliente cliente : clientes) {
	                if (cliente.getCodigo() == codigo) {
	                    return cliente;
	                }
	            }
	        }
	        return null; // Cliente no encontrado
	    }

	 public static void mostrarClientesMayoristas() {
		    boolean hayMayoristas = false;
		    
		    if (clientes != null) {
		        for (Cliente cliente : clientes) {
		            if (cliente instanceof ClienteMayorista) {
		                hayMayoristas = true;
		                System.out.println("Clientes Mayoristas:");
		                ClienteMayorista mayorista = (ClienteMayorista) cliente;
		                System.out.println(cliente.getCodigo() + " - " + mayorista.getRazonSocial());
		            }
		        }
		    }
		    
		    if (!hayMayoristas) {
		        System.out.println("No hay clientes mayoristas registrados.");
		    }
		}

	    public static void mostrarClientesMinoristas() {
             boolean hayMinoristas = false;
		    
		    if (clientes != null) {
		        for (Cliente cliente : clientes) {
		            if (cliente instanceof ClienteMinorista) {
		                hayMinoristas = true;
		                System.out.println("Clientes Minoristas:");
		                ClienteMinorista minorista = (ClienteMinorista) cliente;
		                System.out.println(cliente.getCodigo() + " - " + minorista.getNombre());
		            }
		        }
		    }
		    
		    if (!hayMinoristas) {
		        System.out.println("No hay clientes mayoristas registrados.");
		    }
	    }

}
