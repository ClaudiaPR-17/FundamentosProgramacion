package EjerciciosOpcionales;

import java.util.Scanner;

public class EjercicioFor01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		Scanner lector = new Scanner(System.in);
		/*
		 * Escriba un programa que pida dos números enteros y escriba qué números son pares y cuáles impares
		 *  desde el primero hasta el segundo.
		 */
		
		int num1;
		int num2;
		
		System.out.println("Escriba un número:");
		num1=lector.nextInt();
		
		System.out.println("Ahora otro igual o mayor que "+num1+" :");
		num2=lector.nextInt();
		
		while (num2<num1) {
			System.out.println(num2+" es más pequeño que "+num1+"!");
			System.out.println("Inténtalo otra vez:");
			num2=lector.nextInt();
		}
		
		for(int i=num1;i<=num2;i++) {
			if (i%2==0) {
				System.out.println(i+" es par.");
			} else {
				System.out.println(i+" es impar.");
			}
		}
		
		lector.close();
		
	}

}
