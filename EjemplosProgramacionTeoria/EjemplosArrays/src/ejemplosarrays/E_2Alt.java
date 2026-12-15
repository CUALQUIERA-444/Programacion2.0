package ejemplosarrays;

import java.util.Random;
import java.util.Scanner;

public class E_2Alt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		/*
		 * Programa que lea 10 números por teclado, pida otro más y comprueba 
		 * cuantas veces se repite este últim o entre los 10 introducidos
		 */
		//Se crea el array despues
			int contador = 0;
			int tamaño;
			//Tambien se puede declarar sin inicializar int numeros[] =
			Scanner sc = new Scanner(System.in);
			Random r = new Random();
			//Pedir el tamaño 
			do {
			System.out.println("Introduzca cuantos números desea leer");
			tamaño = sc.nextInt();
			} while(tamaño<=0);
			//Rellenar Array
			int numeros[] = new int[tamaño]; //NegativeSizeArrayException
			System.out.println("Introduce numeros");
			for (int i = 0; i<numeros.length; i++){
				numeros[i] = sc.nextInt(); //Esto depende de la versión
				System.out.println(numeros[i]);
			}
			System.out.println("Introduce un numero y te diremos cuantas veces se repite dicho numero");
			int numero = sc.nextInt();
			
			//Recorrer y comparar el Array
			for (int i = 0; i<numeros.length; i++){
				if(numeros[i] == numero) {
					contador++;
				}
			}
			System.out.println("El número ha aparecido un total de "+contador+" veces");
	}

}
