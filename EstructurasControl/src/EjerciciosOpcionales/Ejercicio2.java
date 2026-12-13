package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
	/*
	 * Escriba un programa que pida dos números enteros y que calcule su división, escribiendo si la división es exacta o no.

	Ejemplo de salida:

	DIVISOR DE NÚMEROS
	Escriba el dividendo: 14
	Escriba el divisor: 5
	La división no es exacta. Cociente: 2 Resto: 4
	DIVISOR DE NÚMEROS
	Escriba el dividendo: 20
	Escriba el divisor: 4
	La división es exacta. Cociente: 5
	
	Mejore el programa anterior haciendo que tenga en cuenta que no se puede dividir por cero
	 * 	
	 */
		
	System.out.println("---------DIVISOR DE NÚMEROS------------");
	//declaramos variables;
	System.out.println("Escriba el dividendo:");
	int num1=lector.nextInt();
	
	System.out.println("Escriba el divisor:");
	int num2=lector.nextInt();
	
	if (num2==0) {
		System.out.println("No se puede dividir por cero");
		System.out.println("Reinicie el programa");
	}else if (num1%num2!=0) {//si la división no es exacta:
		System.out.println("La división no es exacta.");
		System.out.println("Cociente: "+(num1/num2));
		System.out.println("Resultado: "+(num1%num2));
	}else {//si la división es exacta:
		System.out.println("La división es exacta.");
		System.out.println("Cociente: "+(num1/num2));
	}
	
		
		lector.close();
		
	}

}
