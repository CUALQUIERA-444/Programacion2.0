package EjerciciosExcepciones;

import java.util.Scanner;

public class Ejercicio10_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 4. Modifica la función que valida el DNI para que dé error si los primeros
		 * caracteres no son dígitos usando NumberFormatException.
		 */
		String dni;
		int numero;
		String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
		Boolean correcto;
		char l;
		char letra_patron;
		int buscador;
		Scanner sc = new Scanner(System.in);
		do {
			correcto = true;
			System.out.println("Introduce el DNI");
			dni = sc.nextLine();
			try {
				numero = Integer.parseInt(dni.substring(0, 8)); // Esto tambien salta el outofbounds
				// Desde la posicion 0 8 letras
				l = dni.charAt(dni.length() - 1);
				buscador = numero % 23; // Si es incorrecto puede dar un número que no pueda buscar
				letra_patron = letras.charAt(buscador); // El buscador puede ser más alto que la longitud del patrón si
														// no es correcto produciendo una excepción
				if (letra_patron == l) {
					System.out.println("El DNI es válido");
				} else {
					System.out.println("El DNI no es válido vuelva a introducir el DNI");
					correcto = false;
				}
			} catch (NumberFormatException e) {
				System.out.println("Error no se puede convertir en número vuelve a intentarlo");
				correcto = false;
			} catch (StringIndexOutOfBoundsException e) {
				System.out.println("Has accedido a una posición ilegal del String vuelve a intentarlo");
				correcto = false;
			}
		} while (correcto == false);
	System.out.println("El DNI es válido");
	}
}
