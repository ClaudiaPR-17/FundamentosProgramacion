package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		/*
		 * Escriba un programa que pida números decimales mientras 
		 * el usuario escriba número mayores que el primero.
		 */
		
		double num1;
		double num2;
		
		System.out.println("Escribe un número decimal:");
		num1=lector.nextDouble();
		
		System.out.println("Ahora escriba un número decimal más pequeño que el anterior:");
		num2=lector.nextDouble();
		
		do {
		if (num1<num2) {
			System.out.println(num1+" es menor que "+num2+" .Inténtalo de nuevo:");	
			num2=lector.nextDouble();	
		}else if(num1==num2) {
			System.out.println(num1+" es igual que "+num2+" .Inténtalo de nuevo:");	
			num2=lector.nextDouble();
		}
		
		}while (num1<=num2);
		
		System.out.println(num1+" es mayor que "+num2);
		System.out.println("-----FIN DE PROGRAMA-----");
		
		lector.close();
	}

}
