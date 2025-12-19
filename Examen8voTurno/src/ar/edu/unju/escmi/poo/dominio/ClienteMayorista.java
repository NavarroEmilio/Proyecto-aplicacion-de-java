package ar.edu.unju.escmi.poo.dominio;

public class ClienteMayorista extends Cliente {
	private long cuil;
	private String razonSocial;

	public ClienteMayorista() {
		
	}

	public ClienteMayorista(int codigo, String telefono, String direccion, long cuil, String razonSocial) {
		super(codigo, telefono, direccion);
		this.cuil = cuil;
		this.razonSocial = razonSocial;
	}

	public long getCuil() {
		return cuil;
	}

	public void setCuil(long cuil) {
		this.cuil = cuil;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	

}
