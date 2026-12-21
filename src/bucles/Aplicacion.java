package bucles;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion()  {

		Scanner s=new Scanner(System.in);	
		//for(int i=0;i>-1;i++) { //chambonada, esto se hace con while
		System.out.println("Iniciando aplicación...");
		System.out.println("Introduce una opción:");
		System.out.println("1) Tabla de multiplicar.");
		System.out.println("2) Crear una línea de asteriscos.");
		System.out.println("3) Imprimir línea tipo *#*#*#...");
		System.out.println("4) Imprimir línea tipo*#@...");
		System.out.println("5) Cuenta hasta atrás desde un número.");
		System.out.println("6) Imprimir los números entre dos valores.");
		int opcion=s.nextInt();
		switch(opcion) {
		case 1:
			System.out.println("Tabla de multiplicar.");
			System.out.println("Introduce un número para mostrar su tabla:");
			int numero=s.nextInt();
			Bucles.tablaMultiplicar(numero);
			break;
		case 2:
			System.out.println("¿De qué longitud?");
			int longitud=s.nextInt();
			Bucles.imprimirLinea(longitud);
			break;
		case 3:
			System.out.println("¿De qué longitud?");
			int longitudLineaCompleja=s.nextInt();
			Bucles.imprimirOtroTipoDeLinea(longitudLineaCompleja);
			break;
		case 4:
			System.out.println("¿De qué longitud?");
			int longitudOtraLinea=s.nextInt();
			Bucles.imprimirOtroTipoDeLineaMas(longitudOtraLinea);
			break;
		case 5:
			System.out.println("¿Desde qué número contamos?");
			int numeroContar=s.nextInt();
			Bucles.contarHaciaAtras(numeroContar);
			break;
		case 6:
			System.out.println("Introduce el primer valor:");
			int desde=s.nextInt();
			System.out.println("Introduce el segundo valor:");
			int hasta=s.nextInt();
			Bucles.contarIntervalo(desde, hasta);
		default:
			System.out.println("Opción incorrecta.");
			System.out.println("Saliendo del programa...");
			}			
		//} // fin de chambonada
		System.out.println("Saliendo del programa...");
		s.close();
	
	}

	public static void main(String[] args) {
		Aplicacion a = new Aplicacion();
	}

}
