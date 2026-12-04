package Ejercicios_Arrays;

import java.util.Scanner;

public class Ejercicio12_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 5. Queremos llevar las ventas de 6 comerciales. Primero anota el nombre de
		 * los comerciales. Después, mientras lo desee el usuario lee el nombre de
		 * comercial y las unidades vendidas por éste y acumúlalas. Al finalizar muestra
		 * por cada comercial el número de ventas realizadas.
		 */
		Scanner sc = new Scanner(System.in);
		String nombres[] = new String[6];
		int ventas[] = new int[nombres.length];
		int unidades;
		String confirmacion;
		boolean bucle;
		String comercial;
		int posicion;
		for (int i = 0; i < nombres.length; i++) {
			System.out.println("Introduce el nombre de la persona número " + (i + 1));
			nombres[i] = sc.nextLine();
		}
		do {
			do {
				System.out.println("Introduce el nombre del comercial");
				comercial = sc.nextLine();
				posicion = BuscarNombre(nombres, comercial);
				if (posicion == -1) {
					System.out.println("No se ha encontrado al comercial vuelve a intentarlo");
				}
			} while (posicion == -1);
			System.out.println("Introduce las unidades que desea acumular");
			unidades = sc.nextInt();
			sc.nextLine();
			ventas[posicion] += unidades;
			do {
				System.out.println("Desea continuar (SI/NO)");
				confirmacion = sc.nextLine();
				if (!confirmacion.equalsIgnoreCase("SI") && !confirmacion.equalsIgnoreCase("NO")) {
					System.out.println("Opcion no valida vuelve a introducir");
				}
			} while (!confirmacion.equalsIgnoreCase("SI") && !confirmacion.equalsIgnoreCase("NO"));
			if (confirmacion.equalsIgnoreCase("SI")) {
				System.out.println("Ok continuemos");
				bucle = true;
			} else {
				System.out.println("Se mostraran los comerciales y sus ventas");
				bucle = false;
			}
		} while (bucle);
		for (int i = 0; i < nombres.length; i++) {
			System.out.print("Comerciales " + nombres[i]);
			System.out.print(" Ventas " + ventas[i] + "\n");
		}
	}

	public static int BuscarNombre(String nombres[], String comercial) {
		for (int i = 0; i < nombres.length; i++) {
			if (nombres[i].equalsIgnoreCase(comercial)) {
				return i;
			}
		}
		return -1;
	}
}
