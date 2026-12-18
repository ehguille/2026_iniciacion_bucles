package bucles;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion()  {

		Scanner s=new Scanner(System.in);
	

		/*for(int i=1;i<=5;i++) {
				System.out.println(i);
		}
		
		System.out.println("Introduce un número para multiplicar:");
		int numero=s.nextInt();
		Bucles.tablaMultiplicar(numero);*/
		
		System.out.println("Introduce un número para asignar a longitud:");
		int longitud=s.nextInt();
		Bucles.imprimirOtroTipoDeLineaMas(longitud);

		
	}

	public static void main(String[] args) {
		Aplicacion a = new Aplicacion();
	}

}
