package modelo;

public abstract class Concepto {
	
	protected int idConcepto;
	protected int codigo;
	protected String nombre;
	protected float precio;
	
	public Concepto(int idConcepto, int codigo, String nombre, float precio) {
		super();
		this.idConcepto = idConcepto;
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
	}

	public int getIdConcepto() {
		return idConcepto;
	}

	public void setIdConcepto(int idConcepto) {
		this.idConcepto = idConcepto;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Concepto [idConcepto=" + idConcepto + ", codigo=" + codigo + ", nombre=" + nombre + ", precio=" + precio
				+ "]\n";
	}
	
	public abstract boolean estaListoParaConsumir();
}