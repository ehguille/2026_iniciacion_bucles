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
		if(longitud<=0)
			System.err.println("La longitud debe ser positiva.");
		else {
			System.out.println("Se imprime una línea de longitud "+longitud);
			for(int i=0;i<longitud;i++) {
				System.out.print("*");
			}	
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
			if(i%3==0) {
				System.out.print('*');
			}
			else if(i%3==1) {
				System.out.print("#");
			}
			else {//if(i%3==2) es prescindible, porque no hay otra opción.
				System.out.print("@");
			}
		}
	}

	public static void contarHaciaAtras(int numero) {
		for(int i=numero;i>0;i--) {
			System.out.println(i);
		}
		//también valdría
		//for(int i=0;i<numero;i++) {
		//	System.out.println(numero-i);
		//}
	}

	//3,7 --> 4,5,6
	public static void contarIntervalo(int desde, int hasta) {
		for(int i=desde+1;i<hasta;i++)
			System.out.println(i);
	}
	
	//7,3 --> 6,5,4
	public static void contarIntervaloAlReves(int mayor, int menor) {
		for(int i=mayor-1;i>menor;i--)
			System.out.println(i);
	}
	
	public static void generarSumatorio(int numero) {
		int resultado=0;
		for(int i=0;i<=numero;i++) {
			System.out.println("resultado="+resultado+"; i="+i);
			resultado=resultado+i;
		}
		System.out.println("resultado final="+resultado);
	}
	
	

}
