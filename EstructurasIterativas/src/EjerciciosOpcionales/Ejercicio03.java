package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida números enteros mientras sean cada vez más grandes.
		 */
		
		System.out.println("Escriba un número:");
		int num1=lector.nextInt();
		
		int num2;
		
		do {
				System.out.println("Escriba un número mayor que "+num1+":");
				num2=lector.nextInt();
				
		}while (num1<num2);
		
		if (num1>num2) {
			System.out.println(num2+" no es mayor que "+num1+".");
		}else if(num1==num2) {
			System.out.println(num2+" es igual que "+num1+".");
		}
		
		lector.close();
	}

}
