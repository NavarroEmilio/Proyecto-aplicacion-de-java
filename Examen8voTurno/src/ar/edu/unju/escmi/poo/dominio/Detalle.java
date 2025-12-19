package ar.edu.unju.escmi.poo.dominio;

public class Detalle {
	private int cantidad;
	private double importe;
	private Producto producto;
	
	public Detalle() {
		
	}

	public Detalle(int cantidad, double importe, Producto producto) {
		this.cantidad = cantidad;
		this.importe = importe;
		this.producto = producto;
		calcularImporte();
	}


	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		this.importe = importe;
	}
	
	
	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
		calcularImporte();
	}
	
	public void calcularImporte() {
		if (producto != null) {
            this.importe = this.cantidad * this.producto.getPrecio();
        }
		
		
	}

	

}
