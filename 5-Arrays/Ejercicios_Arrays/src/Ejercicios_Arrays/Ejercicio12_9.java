package Ejercicios_Arrays;

import java.util.Random;

public class Ejercicio12_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*
	 * String cad = "Hola";
	 * char cadena [] = cad.toCharArray/() -> 'H' 'o' 'l' 'a'
	 * Convierte una cadena (String) a un array de char
	 * 1 Array donde esta la solucion
	 * Y otro con guiones que es el que muestro al usuario en funcion del nombre de la pelicula
	 */
	String peliculas[] = {"Ulises","La bola negra","En nombre de otro","El buen patron"};
	char anotado[];
	int tam;
	
	Random r = new Random();
	
	char pelicula[] = peliculas[r.nextInt(peliculas.length)].toCharArray();
	tam = pelicula.length;
	
	for (int i= 0; i<tam;i++) {
		System.out.print(pelicula[i]);
	System.out.println();
	anotado = new char[tam];
	for (int j=0;j<tam;j++) {
		if(pelicula[i] != ' ')
			anotado[i] = ' ';
		else
			anotado[i] = ' ';
	}
	anotado[0]=pelicula[0];
	anotado[tam-1]=pelicula[tam-1];
	mostrarPeli(anotado);
	}
	}
	public static void mostrarPeli (char a[]) {
		for (int i=0;i<a.length;i++) {
			System.out.println(a[i]+" ");
		}
	}
	}

