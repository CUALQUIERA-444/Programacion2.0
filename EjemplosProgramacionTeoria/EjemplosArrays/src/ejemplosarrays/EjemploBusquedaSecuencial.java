package ejemplosarrays;

import java.util.Scanner;

public class EjemploBusquedaSecuencial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	int numeros[] = {7,3,2,1,5,6};
	int numero,pos;
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Anota número a buscar:");
	numero=sc.nextInt();
	
	pos=buscar(numeros,numero);
	if(pos==-1) 
		System.out.println("El número no está en el array");
	else 
		System.out.println("Encontrado "+numero+" en la posición "+pos);
	}
  public static int buscar(int numeros[],int num) {
	  for(int i=0; i<numeros.length;i++) {
		  if(num==numeros[i]) 
			  return i;
	  }
	  return -1;
  }
}
