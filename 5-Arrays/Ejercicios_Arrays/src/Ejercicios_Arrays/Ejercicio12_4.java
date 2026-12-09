package Ejercicios_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio12_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 4. Programa que lee 5 nombres de personas. Introducirlos en un array y ordenarlos
alfabéticamente (usar método sort de la clase Arrays). Llevad otro array con el
número de ventas de cada uno de ellos, inicialmente cero. Comprobar si otro
nombre introducido después se encuentra entre esos 5.
 */
	String personas[] = new String[5];
	Scanner sc = new Scanner(System.in);
	int ventas[] = new int[5];
	String individual;
	int unidades;
	for (int i=0;i<personas.length;i++) {
		System.out.println("Introduce el nombre de la persona "+(i+1));
		personas[i] = sc.nextLine().toUpperCase();
	}
	Arrays.sort(personas); //Alfabeticamente
	
	for(int i=0; i<personas.length; i++) {
		System.out.println(personas[i]);
	}
	//Buscar en el Array
	do {
	System.out.println("Introduce el nombre de la persona (Para acabar introduce Fin");
	individual = sc.nextLine();
	if(!individual.equalsIgnoreCase("FIN")) {
	int posicion = Arrays.binarySearch(personas,individual);
	if(posicion >= 0) {
	System.out.println("Introduce el número de ventas a añadir");
	unidades = sc.nextInt();
	sc.nextLine(); //Limpiar buffer
	ventas[posicion] += unidades;
}
	else {
	System.out.println("No se ha encontrado a la persona escriba otros nombres");	
	}
}
	} while (!individual.equalsIgnoreCase("FIN"));
	System.out.println("Resultados");
	for (int i = 0; i<ventas.length;i++) {
		System.out.print("Nombre "+personas[i]+"|");
		System.out.print("Ventas "+ventas[i]+"\n");
	}
}
}