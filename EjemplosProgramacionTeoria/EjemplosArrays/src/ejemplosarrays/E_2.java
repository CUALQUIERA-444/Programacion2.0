package ejemplosarrays;

import java.util.Random;
import java.util.Scanner;

public class E_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * Programa que lea 10 números por teclado, pida otro más y comprueba 
 * cuantas veces se repite este últim o entre los 10 introducidos
 */
	int numeros[] = new int[10];
	int contador = 0;
	Scanner sc = new Scanner(System.in);
	Random r = new Random();
	//Rellenar Array
	for (int i = 0; i<numeros.length; i++){
		numeros[i] =r.nextInt(0,21); //Esto depende de la versión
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
