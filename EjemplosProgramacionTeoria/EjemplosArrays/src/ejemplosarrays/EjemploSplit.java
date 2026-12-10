package ejemplosarrays;

public class EjemploSplit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String cadena = "lunes.martes,miércoles.jueves,viernes.sabado";
String [] resultado = cadena.split("[.,]"); //Simbolos especiales
//Usa la logica del regexp
for (int i = 0; i < resultado.length; i++) {
	System.out.println(resultado[i]);
}
}

}
