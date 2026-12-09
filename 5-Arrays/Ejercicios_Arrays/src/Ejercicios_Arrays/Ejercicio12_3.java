package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 3. El usuario dice cuántos números va a leer, a continación leemos la cantidad de números 
 * indicada y los guardamos en un array. Decid cuántas veces se repite el último número
 */
	int cantidad; 
	int contador = 0;
	int numeros[];
	Scanner sc = new Scanner(System.in);
	do {
	System.out.println("Cuantos números vas a leer?");
	cantidad = sc.nextInt();
		if(cantidad <= 0) {
			System.out.println("La cantidad tiene que ser positiva");
		}
	} while (cantidad <=0);
	numeros = new int[cantidad]; //NegativeArraySizeException en caso de no controlarse ni con un try catch ni con un if 
	//Rellenar Array
	for (int i = 0; i<numeros.length;i++) {
		System.out.println("Introduce el numero "+(i+1));
		numeros[i] = sc.nextInt();
	}
	//Recorrer y comparar
	for (int i = 0; i<numeros.length;i++) {
		if(numeros[i] == numeros[numeros.length-1]) {
			contador++;
		}
	}
	System.out.println("El último número aparece un total de "+contador+" veces");
	}
}
