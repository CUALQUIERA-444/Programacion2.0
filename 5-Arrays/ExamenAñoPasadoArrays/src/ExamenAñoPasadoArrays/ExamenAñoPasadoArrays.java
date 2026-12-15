package ExamenAñoPasadoArrays;

import java.util.Arrays;
import java.util.Scanner;

public class ExamenAñoPasadoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Tenemos dos arrays de tamaño 10. Leemos 10 temperaturas, por cada una de
		 * ellas, si es negativa la introducimos en un array y si no en el otro. (4
		 * ptos) Ordenar ambos arrays. (2 ptos) Me anotan una temperatura y tengo que
		 * decir si está en uno de los dos arrays mediante una función. (4 ptos)
		 */
		double positivos[] = new double[10];
		double negativos[] = new double[10];
		Scanner sc = new Scanner(System.in);
		double temperatura_inicial;
		double temperatura_buscar;
		int pos;
		int contador_pos = 0;
		int contador_neg = 0;
		// Rellenar arrays en función del numero Si es 0 descartarlo
		for (int i = 0; i < 10; i++) {
			do {
				System.out.println("Introduce temperaturas para rellenar los arrays");
				temperatura_inicial = sc.nextDouble();
				if (temperatura_inicial == 0) {
					System.out.println("Esa temperatura no es válida vuelva a intentarlo");
				}
			} while (temperatura_inicial == 0);
			if (temperatura_inicial < 0) {
				negativos[contador_neg] = temperatura_inicial;
				contador_neg++;
			} else {
				positivos[contador_pos] = temperatura_inicial;
				contador_pos++;
			}
		}
		// SE PUEDEN PONER RANGOS PARA QUE LA ORDENACIÓN SOLO SEA PARA AQUELLOS ESPACIOS
		// RELLENOS
		Arrays.sort(positivos, 0, contador_pos);
		Arrays.sort(negativos, 0, contador_neg);
		// Mostrar Arrays
		for (int i = 0; i < contador_pos; i++) {
			System.out.println(positivos[i]);
		}
		for (int j = 0; j < contador_neg; j++) {
			System.out.println(negativos[j]);
		}

		System.out.println("Introduce una temperatura y te diremos si se encuentra en alguno de los dos arrays");
		temperatura_buscar = sc.nextDouble();
		pos = buscar(positivos, negativos, contador_pos, contador_neg, temperatura_buscar);
		if (temperatura_buscar > 0) {
			if (pos != -1) {
				System.out.println("Se encontro la temperatura en el array positivo en la posición " + pos);
			} else {
				System.out.println("No se encontro la temperatura");
			}
		} else {
			if (pos != -1) {
				System.out.println("Se encontro la temperatura en el array negativo en la posición " + pos);
			} else {
				System.out.println("No se encontro la temperatura");
			}
		}
	}

	public static int buscar(double posi[], double negat[], int cont_pos, int cont_neg, double t_b) {
		// LO MISMO CON BINARYSEARCH
		int prueba_neg = Arrays.binarySearch(negat, 0, cont_neg, t_b);
		int prueba_pos = Arrays.binarySearch(posi, 0, cont_pos, t_b);
		if (t_b > 0) {
			if (prueba_pos > -1) {
				return prueba_pos;
			}
		} else {
			if (prueba_neg > -1) {
				return prueba_neg;
			}
		}
		return -1;
	}
}
