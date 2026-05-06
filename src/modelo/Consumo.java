package modelo;

import java.time.LocalDate;

public class Consumo {
	private int idConsumo;
	private LocalDate fecha;
	private Habitacion habitacion;
	private int cantidad;
	private Concepto concepto;
	
	public Consumo(int idConsumo, LocalDate fecha, Habitacion habitacion, int cantidad, Concepto concepto) {
		super();
		this.idConsumo = idConsumo;
		this.fecha = fecha;
		this.habitacion = habitacion;
		this.cantidad = cantidad;
		this.concepto = concepto;
	}
	public int getIdConsumo() {
		return idConsumo;
	}
	public void setIdConsumo(int idConsumo) {
		this.idConsumo = idConsumo;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public Habitacion getHabitacion() {
		return habitacion;
	}
	public void setHabitacion(Habitacion habitacion) {
		this.habitacion = habitacion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public Concepto getConcepto() {
		return concepto;
	}
	public void setConcepto(Concepto concepto) {
		this.concepto = concepto;
	}
	@Override
	public String toString() {
	    return "Consumo [idConsumo=" + idConsumo +
	           ", fecha=" + fecha +
	           ", habitacion=" + habitacion.getNumero() +
	           ", cantidad=" + cantidad +
	           ", concepto=" + concepto.getNombre() + "]\n";
	}

	
	

}
