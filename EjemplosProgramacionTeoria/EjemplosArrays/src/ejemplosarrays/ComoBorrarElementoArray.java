package ejemplosarrays;

import java.util.Scanner;

public class ComoBorrarElementoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numeros[] = {7,2,3,4,8};
		int tam=numeros.length;
		int num,pos;
		Scanner sc = new Scanner(System.in);
		mostrar(numeros,tam);
		do {
			System.out.println("Anota número a borrar:");
			num =sc.nextInt();
			pos=buscar(numeros,num,tam);
			if(pos==-1) {
				System.out.println("No encontrado");
			}
			else {
				borrar(numeros,pos,tam); 
					tam--;
			}
			mostrar(numeros,tam);
		} while(tam > 0);
	}
public static int buscar(int numeros[],int num,int tam) {
	for (int i=0;i<tam;i++) {
		if(numeros[i] == num)
			return i;
	}
	return -1;
}
public static void borrar(int numeros[],int pos,int tam) {
	for(int i=pos; i<tam-1;i++) {
		numeros[i]=numeros[i+1];
	}
}
public static void mostrar(int numeros[], int tam) {
	for (int i =0;i<tam;i++) {
	System.out.println(numeros[i]);	
	}
}
}
