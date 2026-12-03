package EjerciciosAvanzadosExcepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Ejercicio11_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 4. Lee una cadena e intenta extraer una fecha con el formato dd/mm/yyyy de su
contenido (la cadena puede tener otras cosas, por ejemplo “Yo nací el 29/02/1998”).
Los casos en los que no se encuentre ninguna fecha o se encuentren varias deberán
manejarse con excepciones.
 */
	Scanner sc = new Scanner(System.in);
	String cadena;
	LocalDate fechaOculta;
	DateTimeFormatter p = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	System.out.println("Introduce una cadena y trataremos dentro de lo posible extraer la fecha");
	cadena = sc.nextLine();
	fechaOculta = ExtraerFecha(cadena,p);
	}
	public static LocalDate ExtraerFecha(String cadena,DateTimeFormatter p) {
		LocalDate fecha_oculta;
		int buscador;
		int contador_fechas = 0;
		boolean seguir_buscando = true;
		while (seguir_buscando) {
			if(cadena.ma)
			try {
				buscador = cadena.indexOf(contador_fechas)
			}
			catch {
				
			}
		}
		return fecha_oculta;
	}
}
