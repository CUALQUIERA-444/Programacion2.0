package ejemplosarrays;

import java.util.Arrays;
import java.util.Scanner;

public class E_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String iniciales = "0.a5$0.4$0.3$0.2$0.1";
	String separar[] = iniciales.split("\\$");
	Scanner sc = new Scanner(System.in);
	boolean validar;
	//Inicial
	System.out.println("Inicial");
	for (int i = 0; i<separar.length; i++) {
		System.out.println(separar[i]);
	}
	//Transformacion (Sin ordenar)
	System.out.print("Transformar \n");
	double nuevo[] = new double[separar.length];
	for (int i = 0; i<separar.length; i++) {
		validar = true;
		try {
		nuevo[i] = Double.parseDouble(separar[i]);
		System.out.println(nuevo[i]);
		}
		catch (NumberFormatException e) {
			System.out.println("No se pudo hacer la conversión");
			validar = false;
		}
		if(!validar) {
			nuevo[i] = 0;
		}
	}
	//Ordenar y mostrar
	System.out.print("Ordenar \n");
	Arrays.sort(nuevo);
	for (int i = 0; i<separar.length; i++) {
		System.out.println(nuevo[i]);
	}
	System.out.println("Anota número para buscar en el array:");
	double numBuscar = sc.nextDouble();
	int pos = Arrays.binarySearch(nuevo, numBuscar);
	if(pos<0) {
		System.out.println("No existe ese número");
	}
	else 
		System.out.println("El número esta en la posición "+pos);
	}

}
