package modelo;

public class Servicio extends Concepto {
	private boolean requiereReserva;
	private int cantidadPersonas;
	
	public Servicio(int idConcepto, int codigo, String nombre, float precio, boolean requiereReserva,
					int cantidadPersonas) {
		super(idConcepto, codigo, nombre, precio);
		this.requiereReserva = requiereReserva;
		this.cantidadPersonas = cantidadPersonas;
	}

	public boolean isRequiereReserva() {
		return requiereReserva;
	}

	public void setRequiereReserva(boolean requiereReserva) {
		this.requiereReserva = requiereReserva;
	}

	public int getCantidadPersonas() {
		return cantidadPersonas;
	}

	public void setCantidadPersonas(int cantidadPersonas) {
		this.cantidadPersonas = cantidadPersonas;
	}

	public String toString() {
	    return "Servicio [idConcepto=" + idConcepto + ", codigo=" + codigo + ", nombre=" + nombre
	            + ", precio=" + precio + ", requiereReserva=" + requiereReserva
	            + ", cantidadPersonas=" + cantidadPersonas + "]\n";
	}
	
	//CU6
	@Override
	public boolean estaListoParaConsumir() {
		return !requiereReserva;
	}
}
