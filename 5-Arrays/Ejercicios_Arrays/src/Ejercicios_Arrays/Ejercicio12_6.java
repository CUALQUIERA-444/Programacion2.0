package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 6. Leed números de teclado del 0 al 9 hasta que lo desee el usuario. Mostrad al
finalizar cuántos números se han leído de cada uno. Usad un array de frecuencias.
 */
	Scanner sc = new Scanner(System.in);
	int numeros[] = new int[10];
	int n;
	//Array de frecuencias
	//LOS NÚMEROS DEBEN ESTAR ENTRE EL 0 Y EL 9
	do {
		System.out.println("Introduce numeros del 0 al 9 (El programa termina cuando introduces -1");
		n = sc.nextInt();
		if(n < -1 || n > 9) {
			System.out.println("Error ese número no es válido");
		}
		else {
			if (n != -1) {
				numeros[n]++;
			}
		}
	} while (n != -1);
	//Mostrar array
	for (int i = 0; i<numeros.length;i++) {
		System.out.println("Veces que se repite el numero "+i+" = "+numeros[i]);
	}
	}
}
