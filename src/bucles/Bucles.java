package bucles;

public class Bucles {
	
	/*Escribe un programa que pida un número por 
	 * teclado y muestre su tabla de multiplicar 
	 * del 1 al 10 con el formato 7 x 3 = 21.
	 * 
	 * Nota: el número debe pedirse desde la clase
	 * Aplicacion.
	 */
	public static void tablaMultiplicar(int numero) {
		System.out.println("Se va a multiplicar el número "+numero);
		//aquí iría el int i=1
		for(int i=1;i<=10;i++) { //aquí iría el i<=10
			System.out.println(numero+"x"+i+"="+numero*i);
			//aquí iría el i++
		}
	}
	
	/**
	 * Imprime tantos asteriscos como indique longitud.
	 * @param longitud
	 */
	public static void imprimirLinea(int longitud) {
		System.out.println("Se imprime una línea de longitud "+longitud);
		for(int i=0;i<longitud;i++) {
			System.out.print("*");
		}
	}
	
	/**
	 * Igual que imprimirLinea, pero con la estructura *#*#*#
	 * @param longitud
	 */
	public static void imprimirOtroTipoDeLinea(int longitud) {
		System.out.println("Se imprime una línea de longitud "+longitud);
		for(int i=0;i<longitud;i++) {
			if(i%2==0)
				System.out.print('*');
			else
				System.out.print('#');
		}
	}
	
	/**
	 * Igual que el anterior, pero con patrón *#@
	 * @param longitud
	 */
	public static void imprimirOtroTipoDeLineaMas(int longitud) {
		for(int i=0;i<longitud;i++) {
			if(i%3==0)
				System.out.println('*');
			else if(i%3==1)
				System.out.println("#");
			else if(i%3==2)
				System.out.println("@");
		}
	}

}
