package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		/*
		Escriba un programa que pida dos números y que conteste cuál es el menor y cuál el mayor o que escriba que son iguales.

		Ejemplo de salida:

		COMPARADOR DE NÚMEROS
		Escriba un número: 23
		Escriba otro número: 14.5
		Menor: 14.5; Mayor: 23.0
		COMPARADOR DE NÚMEROS
		Escriba un número: 5.0
		Escriba otro número: 5
		Los dos números son iguales.
		 */
		
		//pedimos numeros al usuario:
		
		System.out.println("Escriba un número:");
		float num1=lector.nextInt();
		
		System.out.println("Escriba otro número:");
		float num2=lector.nextInt();
		
		// uno es mayor que el otro
		if (num1!=num2) {
			if (num1>num2) {//si num1 es mas grande que num2
				System.out.println("Mayor: "+num1+"; Menor: "+num2);
			}else {//si num1 es mas pequeño que num2
				System.out.println("Mayor: "+num2+"; Menor: "+num1);
			}
		}else {//si son iguales
			System.out.println("Los dos números son iguales.");
		}
		
		lector.close();
		
	}

}
