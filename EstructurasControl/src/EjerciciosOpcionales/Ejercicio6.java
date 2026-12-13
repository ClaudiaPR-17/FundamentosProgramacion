package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida un año y que escriba si es bisiesto o no.

			Se recuerda que los años bisiestos son múltiplos de 4, pero los múltiplos de 100 no lo son, aunque los múltiplos de 400 sí.
			
			Ejemplo de salida:
			
			COMPROBADOR DE AÑOS BISIESTOS
			Escriba un año y le diré si es bisiesto: 2012
			El año 2012 es un año bisiesto porque es múltiplo de 4 sin ser múltiplo de 100.
			COMPROBADOR DE AÑOS BISIESTOS
			Escriba un año y le diré si es bisiesto: 2010
			El año 2010 no es un año bisiesto.
			COMPROBADOR DE AÑOS BISIESTOS
			Escriba un año y le diré si es bisiesto: 2000
			El año 2000 es un año bisiesto porque es múltiplo de 400.
			COMPROBADOR DE AÑOS BISIESTOS
			Escriba un año y le diré si es bisiesto: 1900
			El año 1900 no es un año bisiesto porque es múltiplo de 100 sin ser múltiplo de 400.
		 */
		
		System.out.println("---------------COMPROBADOR DE AÑOS BISIESTOS---------------");
		System.out.println("Escriba un año y le diré si es bisiesto:");
		int bisiesto=lector.nextInt();
		
		if (bisiesto%400==0) {//si es multiplo de 400
			System.out.println("El año "+bisiesto+" es bisiesto porque es múltiplo de 400.");
		}else if (bisiesto%100==0) {//si es multiplo de 100
			System.out.println("El año "+bisiesto+" no es un año bisiesto porque es múltiplo de 100 sin ser múltiplo de 400.");
		}else if (bisiesto%4==0) {//si es multiple de 4
			System.out.println("El año "+bisiesto+" es un año bisiesto porque es múltiplo de 4.");
		}else {
			System.out.println("El año "+bisiesto+" no es bisiesto");
		}
		
		lector.close();
		
	}

}
