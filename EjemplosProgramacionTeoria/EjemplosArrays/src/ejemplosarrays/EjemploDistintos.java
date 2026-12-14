package ejemplosarrays;

import java.util.Scanner;

public class EjemploDistintos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int numeros[] = new int[5];
	int cont=0,num,pos;
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Introduce un número:");
	numeros[0] = sc.nextInt();
	cont=1;
	
	while(cont<numeros.length) { 
		System.out.println("Introduce otro número");
		num=sc.nextInt();
		pos = buscar(numeros,num,cont);
		if(pos == -1) { //Pos es solo usado como referencia
			numeros[cont] = num;
			cont++;
		}
		else {
			System.out.println("Error el número ya esta en el array");
		}
	}
	System.out.println("El array queda así");
	for(int i=0;i<numeros.length;i++) {
		System.out.println(numeros[i]);
	}
	}
	public static int buscar(int a[], int num, int lim) {
		for (int i=0; i<lim; i++) {
			if (a[i] == num) {
				return i;
			}
		}
	return -1;
	}
}
