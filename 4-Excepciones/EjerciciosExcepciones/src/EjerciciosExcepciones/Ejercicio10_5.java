package EjerciciosExcepciones;

import java.util.Scanner;

public class Ejercicio10_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*
 * 5. Realizar un programa que quiere calcular el total de emisiones de CO2 de varios
vehículos en una ciudad, terminad al anotar F. Hacer una función que reciba el
tipo de distintivo del vehículo (0,E,C,B) y los kms recorridos y devuelva las
emisiones de co2. Por cada km según el tipo de distintivo se producen las
siguientes emisiones:
0: cero
E: 0.001
C: 0.02
B: 0.05
Si la función recibe un distintivo que no es ninguno de los anteriores, devuelve
una excepción propia DistintivoErroneoException.
Emisiones CO² = kms x factor_distintivo
 */
	Scanner sc = new Scanner(System.in);
	char distintivo;
	double km_recorridos;
	double emisiones;
	boolean correcto;
	do {
		correcto = true;
		System.out.println("Introduce el tipo de distintivo del vehículo");
		distintivo = sc.nextLine().charAt(0);
		System.out.println("Introduce los kms recorridos");
		km_recorridos = sc.nextDouble(); 
		sc.nextLine(); //Limpiar Buffer 
		if(distintivo != 'F') {
			try {
		emisiones = CalcularEmisiones(distintivo,km_recorridos);
		System.out.println("Emisiones "+emisiones+"kg/km");
			}
			catch(DistintivoErroneoException e) {
				System.out.println("Distintivo no válido vuelva a intentarlo");
				correcto = false;
			}
			//System.out.println("PENE"); Se ejecuta incluso despues del catch
		}
	} while (distintivo != 'F' && correcto == false);
	}
	public static double CalcularEmisiones(char dist, double km) throws DistintivoErroneoException {
		double emisiones;
		switch(dist) {
		case '0':
		emisiones = 0;
		break;
		case 'E':
		emisiones = 0.001;
		break;
		case 'C':
		emisiones = 0.02;
		break;
		case 'B':
		emisiones = 0.05;
		break;
		default:
		throw new DistintivoErroneoException();
		}
		emisiones = emisiones * km;
		return emisiones;
	}
}
