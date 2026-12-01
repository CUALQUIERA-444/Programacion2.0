package EjerciciosAvanzadosExcepciones;

import java.time.LocalDate;
import java.util.Scanner;

public class Ejercicio11_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 1. Lee dos fechas de teclado en formato dd/mm/aa, de manera que la primera sea
menor que la segunda. Controla con excepciones que la fecha sea correcta.
Haz una función que reciba las dos fechas y si son del mismo mes retorna los días que
hay entre ambas, si no retorna los meses que hay entre ambas.
 */
	Scanner sc = new Scanner(System.in);
	LocalDate fecha1;
	LocalDate fecha2;
	String fech1;
	String fech2;
	System.out.println("Introduce una fecha");
	fech1 = sc.nextLine();
	System.out.println("Introduce una segunda fecha");
	fech2 = sc.nextLine();
	}
}
