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
	int frecuencias[] = new int[10];
	int numero_usuario;
	int posicion;
	int nueva_longitud = 0;
	//Rellenar Array
	for(int i = 0; i<numeros.length;i++) {
		System.out.println("Introduce el número "+(i+1));
		numero_usuario = sc.nextInt();
		numeros[i] = numero_usuario;
	}
	//Sacar una nueva longitud para el array de frecuencias en funcion de la repeticion de los numeros
	for(int i = 0; i<numeros.length;i++) {
		posicion = 0;
		for(int y = 0; y<numeros.length;y++) {
			if(numeros[i] == numeros[y]) {
				posicion++;
				frecuencias[nueva_longitud]++; 
			}
		}
		i+=posicion-1;
		nueva_longitud++;
	}
	int base = frecuencias[0]-1;
	for(int k = 0; k<nueva_longitud;k++) {
		System.out.println("Veces que se repite el "+numeros[base]+" es de "+frecuencias[k]+" veces");
		base += frecuencias[k];	
	}
	//Recorrer segundo array
	
	/*
	 * Ejemplo introducir 10 numeros en un unico array y llevar las cuentas
	 * 1,1,1,2,3,4,5,6,7,8
	 * Recorres esto usando cada numero y vas llenando el array que quedaria asi
	 * 3,1,1,1,1,1,1,1 TENGO UNA IDEA
	 * Como imprimir ambos resultados?
	 * No se 
	 * 
	 */
	}
}
