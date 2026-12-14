package ejemplosarrays;

public class EjemploBurbuja {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numeros[] = {7,1,4,3,2,9,5,6};
		burbuja(numeros,numeros.length);
		System.out.println("Mi array ordenado mayor a menor es:");
		for (int i = 0; i<numeros.length;i++) {
			System.out.println(numeros[i]);
		}
	}
	public static void burbuja(int v[], int TAM)
	{
	int j,k,aux;
	for(j=1;j<TAM;j++) // Doy tantas vueltas como elementos tenga mi array menos 1
	for (k=0; k<TAM-j;k++) // En cada vuelta llevo el elemento mayor al final del array
	if (v[k]<v[k+1]) // Si un elemento es mayor que el siguiente, los intercambio
	{
	aux=v[k];
	v[k]=v[k+1];
	v[k+1]=aux;
	}
	}
}
