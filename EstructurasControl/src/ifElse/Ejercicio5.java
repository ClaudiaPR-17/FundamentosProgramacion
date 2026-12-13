package ifElse;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner lector = new Scanner (System.in);
		
		System.out.println("-------EJERCICIO 5---------");
		System.out.println("Ver si un número es par y múltiplo de 3");	
		//Pedimos el numero
		System.out.println("Dame un numero:");
		int numero=lector.nextInt();
		
		//SI es par y multiplo de 3
		if (numero %2==0 && numero%3==0) {
			System.out.println(numero+" es par y múltiplo de 3.");
		}
		
		//SI es par y no multiplo de 3
		if (numero %2==0 && numero%3!=0) {
			System.out.println(numero+" es par, pero no múltiplo de 3.");
		}
		
		//SI es impar y multiplo de 3
		if (numero %2!=0 && numero%3==0) {
			System.out.println(numero+" es impar y múltiplo de 3.");
		}
		
		//SI es impar y no multiplo de 3
		if (numero %2!=0 && numero%3!=0) {
			System.out.println(numero+" es impar, pero no múltiplo de 3.");
		}
		lector.close();
	}

}
