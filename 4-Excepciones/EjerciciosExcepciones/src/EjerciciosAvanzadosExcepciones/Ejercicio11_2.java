package EjerciciosAvanzadosExcepciones;

import java.util.Scanner;

public class Ejercicio11_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 2. Lee dos cadenas. Haz una función que devuelva el número de veces que la primera
está incluida en la segunda. Devuelve una excepción propia si cualquiera de las dos
está vacía.
 */
	Scanner sc = new Scanner(System.in);
	String cad1;
	String cad2;
	int contador_apariciones;
	Boolean valido;
	do {
		valido = true;
		System.out.println("Introduce 2 cadenas");
		cad1 = sc.nextLine().toUpperCase();
		cad2 = sc.nextLine().toUpperCase();
		try {
			contador_apariciones = ContarApariciones(cad1,cad2);
			System.out.println("La segunda cadena aparece "+contador_apariciones+ " veces");
		}
		catch (StringVacioException e) {
			System.out.println("Ninguna de las 2 cadenas puede estar vacía");
			valido = false;
		}
	} while (!valido);
	}
	public static int ContarApariciones(String cad1, String cad2) throws StringVacioException {
		if(cad1.length() == 0 || cad2.length() == 0) {
			throw new StringVacioException();
		}
		else {
			boolean seguir = true;
			int nueva_posicion = 0;
			int buscador;
			int contador = 0;
			while (seguir == true) {
				buscador = cad2.indexOf(cad1,nueva_posicion);
				if (buscador >= 0) {
					nueva_posicion =  buscador + cad1.length(); //Para que empieze en una posicion distinta le sumas la longitud de la primera
					contador++;
				}
				else {
					seguir = false;
				}
			}
			return contador;
		}
	}
}
