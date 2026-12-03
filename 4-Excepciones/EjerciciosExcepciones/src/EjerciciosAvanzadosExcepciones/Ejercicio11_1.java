package EjerciciosAvanzadosExcepciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Ejercicio11_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 1. Lee dos fechas de teclado en formato dd/mm/aa, de manera que la primera
		 * sea menor que la segunda. Controla con excepciones que la fecha sea correcta.
		 * Haz una función que reciba las dos fechas y si son del mismo mes retorna los
		 * días que hay entre ambas, si no retorna los meses que hay entre ambas.
		 */
		Scanner sc = new Scanner(System.in);
		LocalDate fecha1;
		int tiempo;
		LocalDate fecha2;
		String fech1;
		String fech2;
		DateTimeFormatter p = DateTimeFormatter.ofPattern("dd/MM/yy");
		Boolean valido;
		do {
			valido = true;
			System.out.println("Introduce una fecha");
			fech1 = sc.nextLine();
			System.out.println("Introduce una segunda fecha");
			fech2 = sc.nextLine();
			try {
				fecha1 = LocalDate.parse(fech1, p);
				fecha2 = LocalDate.parse(fech2, p);
				if (!fecha1.isBefore(fecha2)) { //Las fechas iguales las da por validas de ahi el cambio
					System.out.println("La primera fecha debe ser menor que la segunda vuelva a intentarlo");
					valido = false;
				} else {
					tiempo = ExtraerTiempo(fecha1, fecha2);
					if (fecha1.getMonth().getValue() == fecha2.getMonth().getValue()) {
						System.out.println("Hay " + tiempo + " dias entre ambas fechas");
					} else {
						System.out.println("Hay " + tiempo + " meses entre ambas fechas");
					}
				}
			} catch (DateTimeParseException e) {
				System.out.println("La fecha introducida es incorrecta vuelve a intentarlo");
				valido = false;
			}
		} while (!valido);
	}

	public static int ExtraerTiempo(LocalDate fecha1, LocalDate fecha2) {
		if (fecha1.getMonth().getValue() == fecha2.getMonth().getValue() && fecha1.getYear() == fecha2.getYear()) {
			return (int) ChronoUnit.DAYS.between(fecha1, fecha2);
		} else {
			return (int) ChronoUnit.MONTHS.between(fecha1, fecha2);
		}
	}
}
