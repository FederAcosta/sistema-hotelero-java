package test;

import java.time.LocalDate;
import java.util.List;

import modelo.Concepto;
import modelo.Consumo;
import modelo.Habitacion;
import modelo.Servicio;
import modelo.Sistema;

public class Test {

	public static void main(String[] args) {
		
		Sistema sis = new Sistema();
		
		System.out.println("Punto 1");
		
		try {
		sis.agregarHabitacion(100, "Individual");
		sis.agregarHabitacion(200, "Doble");
		sis.agregarHabitacion(300, "Triple");
		sis.agregarHabitacion(400, "Cuadruple");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println(sis.getLstHabitaciones());
		
		System.out.println("Punto 2");
		
		try {
			sis.agregarProducto(1111, "Agua Mineral 500ml", 3000, "Botella", 0);
			sis.agregarProducto(2222, "Pizza Individual", 10000, "Unidad", 20);
			sis.agregarProducto(3333, "Barra de cereal", 1500, "Paquete", 0);
			sis.agregarServicio(4444, "Desayuno Buffet", 12000, true, 1);
			sis.agregarServicio(5555, "Masaje", 50000, true, 2);
			sis.agregarServicio(6666, "Servicio de Lavanderia", 7000, false, 1);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println(sis.getLstConceptos());
		
		
		System.out.println("Punto 3");

		try {
		    Habitacion h = sis.traerHabitacion(100);
		    Concepto c = sis.traerConcepto(1111);
		    sis.agregarConsumo(LocalDate.of(2025, 10, 2), h, 1, c);
		    
		    Habitacion h2 = sis.traerHabitacion(200);
		    Concepto c2 = sis.traerConcepto(6666);
		    sis.agregarConsumo(LocalDate.of(2025, 10, 4), h2, 1, c2);
		    
		    Habitacion h3 = sis.traerHabitacion(300);
		    Concepto c3 = sis.traerConcepto(2222);
		    sis.agregarConsumo(LocalDate.of(2025, 10, 10), h3, 2, c3);
		    
		    Habitacion h4 = sis.traerHabitacion(400);
		    Concepto c4 = sis.traerConcepto(5555);
		    sis.agregarConsumo(LocalDate.of(2025, 10, 8), h4, 1, c4);
		    
		    Habitacion h5 = sis.traerHabitacion(100);
		    Concepto c5 = sis.traerConcepto(4444);
		    sis.agregarConsumo(LocalDate.of(2025, 10, 10), h5, 2, c5);
		    
		    Habitacion h6 = sis.traerHabitacion(200);
		    Concepto c6 = sis.traerConcepto(3333);
		    sis.agregarConsumo(LocalDate.of(2025, 10, 12), h6, 1, c6);
		    
		} catch (Exception e) {
		    System.out.println(e.getMessage());
		}
		
		System.out.println(sis.getLstConsumos());
		
		
		System.out.println("Punto 4");
		
		try {
			Habitacion h = sis.traerHabitacion(200);
			List<Consumo> lista = sis.traerConsumosPorFecha(h, 
					LocalDate.of(2025, 10, 1), 
					LocalDate.of(2025, 10, 12));
			
			System.out.println(lista);
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Punto 5");
		
		try {
			List<Concepto> lista = sis.traerConceptosListosPorPrecio(20000);
			System.out.println(lista);
			
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
			
		System.out.println("Punto 6");
		
		try {
			List<Servicio> lista = sis.traerServiciosConReserva();
			System.out.println(lista);
					
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Punto 7");
		
		try {
			sis.agregarHabitacion(300, "Triple");
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		System.out.println("Punto 8");
		
		try {
			Habitacion h = sis.traerHabitacion(300);
			Concepto c = sis.traerConcepto(1111);
			sis.agregarConsumo(LocalDate.of(2025, 10, 14), h, 0, c);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
