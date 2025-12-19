package ar.edu.unju.escmi.poo.dominio;

public class ClienteMinorista extends Cliente {
	private int dni;
	private String nombre;
	
	
	public ClienteMinorista() {
		
	}


	public ClienteMinorista(int codigo, String telefono, String direccion, int dni, String nombre) {
		super(codigo, telefono, direccion);
		this.dni = dni;
		this.nombre = nombre;
	}


	public int getDni() {
		return dni;
	}


	public void setDni(int dni) {
		this.dni = dni;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	

}
