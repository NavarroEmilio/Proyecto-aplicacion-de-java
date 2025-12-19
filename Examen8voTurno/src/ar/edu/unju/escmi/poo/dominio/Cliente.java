package ar.edu.unju.escmi.poo.dominio;

public abstract class Cliente {
	
	protected int codigo;
	protected String telefono;
	protected String direccion;
	
	public Cliente() {
		
	}
	
	

	public Cliente(int codigo, String telefono, String direccion) {
		super();
		this.codigo = codigo;
		this.telefono = telefono;
		this.direccion = direccion;
	}



	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	
	
	

}
