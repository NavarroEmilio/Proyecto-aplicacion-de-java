package ar.edu.unju.escmi.poo.collections;

import java.util.ArrayList;

import java.util.List;


import ar.edu.unju.escmi.poo.dominio.Factura;

public abstract class CollectionFactura {
	
	public static List<Factura> facturas;
	
	public static void agregarFactura(Factura factura) {
		if(facturas == null) {
			facturas = new ArrayList<Factura>();
		}
		facturas.add(factura);
	}
	
	public static Factura buscarFacturaCliente(int codigoCliente) {
        Factura facturaEncontrada = null;
        if (facturas != null) {
            for (Factura factura : facturas) {
                if (factura.getCliente().getCodigo() == codigoCliente) {
                    facturaEncontrada = factura;
                    break; // Una vez encontrada la factura, se termina la búsqueda
                }
            }
        }
        return facturaEncontrada;
	}
	
	public static void mostrarFacturas() {
        System.out.println("Listado de facturas:");
        if (facturas != null) {
            for (Factura factura : facturas) {

                factura.mostrarFactura();
            }
        } else {
            System.out.println("No hay facturas registradas.");
        }
    }

}
