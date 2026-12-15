package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 7. Leed de teclado 2 arrays de 5 números Decid:
 * a) Que números están en los dos arrays.
 * b) Que números aparecen sólo en el primer array.
 */
	Scanner sc = new Scanner(System.in);
	int primer_array[] = new int[5];
	int segundo_array[] = new int[5];
	//Rellenar arrays
	for (int i = 0;i<primer_array.length;i++) {
		System.out.println("Introduce números para rellenar el primer array");
		primer_array[i] = sc.nextInt();
		System.out.println("Introduce números para rellenar el segundo array");
		segundo_array[i] = sc.nextInt();
	}
	//Parte 1 comparar ambos arrays
	int comunes[] = BuscarComunes(primer_array,segundo_array);
	//Mostrar array 
	for (int i = 0;i<comunes.length;i++) {
		System.out.print(comunes[i]+" ");
	}
	System.out.println();
	//Parte 2 lo mismo pero solo aquellos que aparezcan en el primero
	int soloprimero[] = BuscarPrimero(primer_array,segundo_array);
	for (int i = 0;i<soloprimero.length;i++) {
		System.out.print(soloprimero[i]+" ");
	}
	}
	public static int[]BuscarComunes(int uno[],int dos[]) {
		int comunes[] = new int[uno.length];
		int contador = 0;
		for(int i = 0; i<uno.length;i++) {
			for(int y = 0; y<dos.length;y++) {
				if(uno[i] == dos[y]) {
					comunes[contador] = uno[i];
					contador++;
				}
			}
		}
		int resultado[] = new int[contador];
		for (int i = 0; i<resultado.length;i++) {
			resultado[i] = comunes[i];
		}
		return resultado;
	}
	public static int[]BuscarPrimero(int uno[],int dos[]) {
		int diferente[] = new int[uno.length];
		int contador = 0;
		boolean parar;
		for(int i = 0; i<uno.length;i++) {
			parar = false;
			for(int y = 0; y<dos.length;y++) {
				if(uno[i] == dos[y]) {
					parar = true;
					continue;
				}
			}
			if(!parar) {
			   diferente[contador] = uno[i];
			   contador++;
			}
		}
		int resultado[] = new int[contador];
		for (int i = 0; i<resultado.length;i++) {
			resultado[i] = diferente[i];
		}
		return resultado;
	}
}
