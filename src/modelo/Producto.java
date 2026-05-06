package modelo;

public class Producto extends Concepto {
	private String unidadMedida;
	private int minutosPreparacion;
	
	
	
	public Producto(int idConcepto, int codigo, String nombre, float precio,String unidadMedida, int minutosPreparacion) {
		super(idConcepto, codigo, nombre, precio);
		this.unidadMedida = unidadMedida;
		this.minutosPreparacion = minutosPreparacion;
	}


	public String getUnidadMedida() {
		return unidadMedida;
	}
	public void setUnidadMedida(String unidadMedida) {
		this.unidadMedida = unidadMedida;
	}
	public int getMinutosPreparacion() {
		return minutosPreparacion;
	}
	public void setMinutosPreparacion(int minutosPreparacion) {
		this.minutosPreparacion = minutosPreparacion;
	}
	@Override
	public String toString() {
	    return "Producto [idConcepto=" + idConcepto + ", codigo=" + codigo + ", nombre=" + nombre
	            + ", precio=" + precio + ", unidadMedida=" + unidadMedida
	            + ", minutosPreparacion=" + minutosPreparacion + "]\n";
	}
	
	//CU6
	@Override
	public boolean estaListoParaConsumir() {
		return minutosPreparacion == 0;
	}
}
