package modelo;

public class Habitacion {
	private int idHabitacion;
	private int numero;
	private String tipo;
	
	public Habitacion(int idHabitacion, int numero, String tipo) {
		super();
		this.idHabitacion = idHabitacion;
		this.numero = numero;
		this.tipo = tipo;
	}
	public int getIdHabitacion() {
		return idHabitacion;
	}
	public void setIdHabitacion(int idHabitacion) {
		this.idHabitacion = idHabitacion;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	@Override
	public String toString() {
		return "Habitacion [idHabitacion=" + idHabitacion + ", numero=" + numero + ", tipo=" + tipo + "]\n";
	}
	

}
