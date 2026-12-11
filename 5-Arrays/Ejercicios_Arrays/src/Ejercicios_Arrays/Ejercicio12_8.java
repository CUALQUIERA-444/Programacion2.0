package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 8. Dado un array de 10 números decid cual es el número que más se repite.
 */
	Scanner sc = new Scanner(System.in);
	int numeros[] = new int[10];
	//Rellenar Array 
	for (int i = 0; i<numeros.length;i++) {
		System.out.println("Introduce números para rellenar el Array");
		numeros[i] = sc.nextInt();
	}
	//Usar bucle anidado para la creacion del array de frecuencias
	int repeticiones[] = new int[numeros.length];
	int contador = 0;
	int nueva_longitud = 0;
	for(int i = 0; i<repeticiones.length;i++) {
		for (int y = 0; y<repeticiones.length;y++) {
			if(numeros[i] == numeros[y]) {
				contador++;
				repeticiones[nueva_longitud] += contador;
				nueva_longitud++;
			}
		}
	int repeticiones_def[] = new int[nueva_longitud];
	for (int k = 0; k<repeticiones_def.length;k++) {
		repeticiones_def[k] = repeticiones[k];
	}
	//Ver el numero
	
	}
	}
}
