package EjerciciosAvanzadosExcepciones;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio11_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 3. Haz un juego interactivo donde el ordenador genera una fecha secreta y el usuario
trata de averiguarla. El usuario va haciendo preguntas en las que indica una fecha y el
ordenador responde si la fecha secreta es mayor o menor que la introducida. El juego
termina cuando se averigua la fecha. Los casos en los que el usuario no introduzca una
fecha con un formato válido deben manejarse con excepciones.
 */
	Scanner sc = new Scanner(System.in);
	//Generador de fechas secretas
	LocalDate fecha = null;
	LocalDate fecha2 = null;
	String fech_usuario;
	DateTimeFormatter p = DateTimeFormatter.ofPattern("d/M/yyyy");
	int dia;
	int mes;
	int año;
	boolean valido;
	Random r = new Random();
	do {
		valido = true;
		dia = r.nextInt(31)+1;
		mes = r.nextInt(12)+1;
		año = r.nextInt(100)+2000;
		try {
			fecha = LocalDate.of(año, mes, dia);
		}
		catch (DateTimeException e) {
			//System.out.println("No se pudo formar la fecha");
			valido = false;
		}
	} while (!valido);
	System.out.println(fecha.format(p));
	do {
		System.out.println("Introduce la fecha");
		valido = true;
		fech_usuario = sc.nextLine();
		try {
			fecha2 = LocalDate.parse(fech_usuario, p);
			//Nota LocalDate puede comparar bien sin ningun problema fechas en distintos formatos pues internamente se comparan con el mismo formato ya que lo otro solo es usado para el parse
			//O el format respectivamente al menos de lo que yo se utilizar
			if(fecha2.isAfter(fecha)) {
				System.out.println("La fecha introducida es mayor a la fecha secreta");
			}
			else if(fecha2.isBefore(fecha)) {
				System.out.println("La fecha introducida es menor a la fecha introducida");
			}
		}
		catch (DateTimeParseException e) {
			System.out.println("Error la fecha no es válida vuelve a intentarlo");
			valido = false;
		}
	} while (!valido || !fecha.isEqual(fecha2));
	System.out.println("Has adivinado la fecha secreta felicidades");
	}
}
