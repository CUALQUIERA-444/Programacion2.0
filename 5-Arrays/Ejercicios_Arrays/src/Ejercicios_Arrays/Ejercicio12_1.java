package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 1. Leed 10 números en un array. Una vez leídos todos recorred el array y mostrad los que son pares
 * recorredlo de nuevo para mostrar los impares
 */
	Scanner sc = new Scanner(System.in);
	int numeros[] = new int[10];
	for(int i = 0; i<numeros.length;i++) {
		System.out.println("Introduce el numero "+(i+1));
		numeros[i] = sc.nextInt();
	}
	//Mostrar pares 
	for(int i = 0; i<numeros.length-1;i++) {
		if(numeros[i] % 2 == 0 ) {
			System.out.println("Par "+numeros[i]);
		}
	}
	//Mostrar impares
	for(int i = 0; i<numeros.length-1;i++) {
		if(numeros[i] % 2 != 0) {
			System.out.println("Impar "+numeros[i]);
		}
	}
	}

}
