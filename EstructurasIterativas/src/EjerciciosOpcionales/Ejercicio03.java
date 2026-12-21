package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida números enteros mientras sean cada vez más grandes.
		 */
		
		int num1;
		int num2;
		
		System.out.println("CADA VEZ MÁS GRANDE");
		
		System.out.println("Escriba un número:");
		num1=lector.nextInt();
		
		System.out.println("Ahora otro más grande que "+num1);
		num2=lector.nextInt();
		
		while (num1<num2) {
			num1=num2;
			System.out.println("Ahora otro más grande que "+num1);
			num2=lector.nextInt();
		}
		
		if (num1==num2) {
			System.out.println("Los dos números son iguales.");
		} else if(num1>num2) {
			System.out.println(num1+" es más grande que "+num2+".");
		}
		
		System.out.println("Fin del programa");
		
		
		lector.close();
	}

}
