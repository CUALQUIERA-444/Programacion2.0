package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/* 2. Leed 5 números en un array, sólo dejad introducir cada número si es positivo, si no lo es 
 * volved a pedirlo hasta que lo sea. Después recorred el array y mostrad sus cuadrados.
 */
	Scanner sc = new Scanner(System.in);
	boolean valido = true;
	int numeros[] = new int[5];
	int numero_usuario;
	for (int i = 0; i<numeros.length;i++) {
		valido = true;
		while (valido) {
			System.out.println("Introduce el número "+(i+1));
			numero_usuario = sc.nextInt();
			if(numero_usuario <= 0) {
				System.out.println("No es válido el número vuelva a intentarlo");
			}
			else {
				valido = false;
				numeros[i] = numero_usuario;
			}
		}
	}
	//Mostrar cuadrados
	for (int i = 0; i<numeros.length;i++) {
			int cuadrado = numeros[i] * numeros[i];
			System.out.println("Cuadrados "+cuadrado);
	}
}
}
