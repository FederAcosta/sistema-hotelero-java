package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sistema {
	private List<Habitacion> lstHabitaciones;
	private List<Concepto> lstConceptos;
	private List<Consumo> lstConsumos;
	
	public Sistema(List<Habitacion> lstHabitaciones, List<Concepto> lstConceptos, List<Consumo> lstConsumos) {
		super();
		this.lstHabitaciones = lstHabitaciones;
		this.lstConceptos = lstConceptos;
		this.lstConsumos = lstConsumos;
	}
	public Sistema() {
		lstHabitaciones = new ArrayList<Habitacion>();
		lstConceptos = new ArrayList<Concepto>();
		lstConsumos = new ArrayList<Consumo>();

	}
	
	public List<Habitacion> getLstHabitaciones() {
		return lstHabitaciones;
	}
	public void setLstHabitaciones(List<Habitacion> lstHabitaciones) {
		this.lstHabitaciones = lstHabitaciones;
	}
	public List<Concepto> getLstConceptos() {
		return lstConceptos;
	}
	public void setLstConceptos(List<Concepto> lstConceptos) {
		this.lstConceptos = lstConceptos;
	}
	public List<Consumo> getLstConsumos() {
		return lstConsumos;
	}
	public void setLstConsumos(List<Consumo> lstConsumos) {
		this.lstConsumos = lstConsumos;
	}
	@Override
	public String toString() {
		return "Sistema [lstHabitaciones=" + lstHabitaciones + ", lstConceptos=" + lstConceptos + ", lstConsumos="
				+ lstConsumos + "]";
	}
	
	//CU1
	public Habitacion traerHabitacion(int numero) {
		int i = 0;
		Habitacion encontrada = null;
		
		while(i < lstHabitaciones.size() && encontrada == null) {
			Habitacion h = lstHabitaciones.get(i);
			if(h.getNumero() == numero) {
				encontrada = h;
			}
			i++;
		}
		return encontrada;
	}
	
	//CU2
	public boolean agregarHabitacion(int numero, String tipo) throws Exception{
		if(traerHabitacion(numero) != null) {
			throw new Exception("ERROR: Ya existe habitacion con numero " + numero);
		}
		
		int nuevoId = 1;
		if(!lstHabitaciones.isEmpty()) {
			Habitacion ultima = lstHabitaciones.get(lstHabitaciones.size() -1);
			nuevoId = ultima.getIdHabitacion() +1;
		}
		
		Habitacion nueva = new Habitacion(nuevoId, numero, tipo);
		lstHabitaciones.add(nueva);
		
		return true;
	}
	
	//CU3
	public Concepto traerConcepto(int codigo) {
		int i = 0;
		Concepto encontrado = null;
		
		while(i < lstConceptos.size() && encontrado == null) {
			Concepto o = lstConceptos.get(i);
			if(o.getCodigo() == codigo) {
				encontrado = o;
			}
			i++;
		}
		return encontrado;
	}
	
	//CU4
	public boolean agregarProducto(int codigo, String nombre, float precio, String unidadMedida, int minutosPreparacion) throws Exception {
		if(traerConcepto(codigo) != null) {
			throw new Exception("ERROR: Ya existe concepto con codigo " + codigo);
		}
		
		int nuevoId = 1;
		if(!lstConceptos.isEmpty()) {
			Concepto ultimo = lstConceptos.get(lstConceptos.size() -1);
			nuevoId = ultimo.getIdConcepto();
		}
		
		Producto nuevo = new Producto(nuevoId, codigo, nombre, precio, unidadMedida, minutosPreparacion);
		lstConceptos.add(nuevo);
		
		return true;
	}
	
	//CU5
	public boolean agregarServicio(int codigo, String nombre, float precio, boolean requiereReserva, int cantidadPersonas) throws Exception{
		if(traerConcepto(codigo) != null) {
			throw new Exception("ERROR: Ya existe concepto con codigo " + codigo);
		}
		
		int nuevoId = 1;
		if(!lstConceptos.isEmpty()) {
			Concepto ultimo = lstConceptos.get(lstConceptos.size() - 1);
			nuevoId = ultimo.getIdConcepto() + 1;
		}
		
		Servicio nuevo = new Servicio(nuevoId, codigo, nombre, precio, requiereReserva, cantidadPersonas);
		lstConceptos.add(nuevo);
		
		return true;
	}
	
	//CU7
	public Consumo traerConsumo(LocalDate fecha, Habitacion habitacion, Concepto concepto) {
		int i = 0;
		Consumo encontrado = null;
		
		while(i < lstConsumos.size() && encontrado == null) {
			Consumo c = lstConsumos.get(i);
			if(c.getFecha().equals(fecha) 
					&& c.getHabitacion().equals(habitacion) 
					&& c.getConcepto().equals(concepto)) {
				encontrado = c;
			}
			i++;
		}
		return encontrado;
	}
	
	//CU8
	public boolean agregarConsumo(LocalDate fecha, Habitacion habitacion, int cantidad, Concepto concepto) throws Exception{
		if(cantidad <= 0) {
		    throw new Exception("ERROR: La cantidad no puede ser menor o igual a 0");
		}
		
		if(traerConsumo(fecha, habitacion, concepto) != null) {
			throw new Exception("ERROR: Ya existe consumo para esa fecha, habitacion y concepto");
		}
		
		int nuevoId = 1;
		
		if(!lstConsumos.isEmpty()) {
			Consumo ultimo = lstConsumos.get(lstConsumos.size() - 1);
			nuevoId = ultimo.getIdConsumo() + 1;
		}
		
		Consumo nuevo = new Consumo(nuevoId, fecha, habitacion, cantidad, concepto);
		lstConsumos.add(nuevo);
		
		return true;
		
	}
	
	//CU9
	public List<Consumo> traerConsumosPorFecha(Habitacion habitacion, LocalDate fechaDesde, LocalDate fechaHasta){
		int i = 0;
		List<Consumo> resultado = new ArrayList<>();
		
		while(i < lstConsumos.size()) {
			Consumo c = lstConsumos.get(i);
			if(c.getHabitacion().equals(habitacion)
					&& !c.getFecha().isBefore(fechaDesde)
			        && !c.getFecha().isAfter(fechaHasta))  {
				resultado.add(c);
			}
			i++;
		}
		return resultado;
	}
	
	//CU10
	public List<Concepto> traerConceptosListosPorPrecio(float precioHasta){
		int i = 0;
		List<Concepto> resultado = new ArrayList<>();
		
		while(i < lstConceptos.size()) {
			Concepto c = lstConceptos.get(i);
			if(c.estaListoParaConsumir() && c.getPrecio() < precioHasta) {
				resultado.add(c);
			}
			i++;
		}
		return resultado;
	}
	
	//CU11
	public List<Servicio> traerServiciosConReserva(){
		 int i = 0;
		 List<Servicio> resultado = new ArrayList<>();
		 
		 while(i < lstConceptos.size()) {
			 Concepto c = lstConceptos.get(i);
			 if(c instanceof Servicio) {
				 Servicio s = (Servicio) c;
				 
				 if(s.isRequiereReserva()) {
					 resultado.add(s);
				 }
			 }
			 i++;
		 }
		 return resultado;
	}
}