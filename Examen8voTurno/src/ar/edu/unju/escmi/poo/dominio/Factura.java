package ar.edu.unju.escmi.poo.dominio;

import java.time.LocalDate;
import java.util.List;

public class Factura {
	private LocalDate fecha;
	private int nroFactura;
	private List<Detalle> detalles;
	private Cliente cliente;
	
	public Factura() {
		
	}
	
	
	public Factura(LocalDate fecha, int nroFactura, List<Detalle> detalles, Cliente cliente) {
		super();
		this.fecha = fecha;
		this.nroFactura = nroFactura;
		this.detalles = detalles;
		this.cliente = cliente;
	}


	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public int getNroFactura() {
		return nroFactura;
	}

	public void setNroFactura(int nroFactura) {
		this.nroFactura = nroFactura;
	}
	
	

	public Cliente getCliente() {
		return cliente;
	}


	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}


	public double calcularTotal() {
		double total = 0;
		for(Detalle det : detalles) {
			total = total + det.getImporte();
		}
		return total;
	}
	
	public void mostrarFactura() {
		System.out.println("------------------------------------------------- FACTURA --------------------------------------------------");
    	System.out.printf("| Fecha: %9s %65s N° de Factura: %-5d | %n",fecha,"",nroFactura);
    	if(cliente instanceof ClienteMayorista) {
    		ClienteMayorista cli = (ClienteMayorista)cliente;
    		System.out.printf("| Cliente: %-95s | %n",cli.getRazonSocial());
    	}else {
    		ClienteMinorista cli = (ClienteMinorista)cliente;
    		System.out.printf("| Cliente: %-95s | %n",cli.getNombre());
    	}
    	System.out.println("------------------------------------------------------------------------------------------------------------");
		System.out.printf("| %-4s | %-62s | %-9s | %-5s | %-12s | %n","COD","DESCRIPCION","PRECIO U.","CANT.","IMPORTE");
		System.out.println("------------------------------------------------------------------------------------------------------------");
		for(Detalle detalle : this.detalles) {
			System.out.printf("| %-4d | %-62s | %9.2f | %5d | %12.2f | %n",detalle.getProducto().getCodigo(),detalle.getProducto().getDescripcion(),detalle.getProducto().getPrecio(),detalle.getCantidad(),detalle.getImporte());
		}
		System.out.println("------------------------------------------------------------------------------------------------------------");
		System.out.printf("%83s | %5s | %12.2f | %n"," ","TOTAL",calcularTotal());
	}

}
