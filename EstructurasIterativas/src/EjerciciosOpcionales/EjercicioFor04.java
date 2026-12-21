package EjerciciosOpcionales;

import java.util.Scanner;

public class EjercicioFor04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pregunte cuántos números se van a introducir, pida esos números, 
		 * y muestre un mensaje cada vez que un número no sea mayor que el anterior.
		 */
		
		
		int cont;
		
		System.out.println("Cuantos valores va a introducir?");
		cont=lector.nextInt();
		
		while (cont<=0) {
			System.out.println("Imposible!");
			System.out.println("Cuantos valores va a introducir?");
			cont=lector.nextInt();
		}
		
		System.out.println("Escriba un número:");
		int num1=lector.nextInt();
		cont--;
		
		for (int i=cont;i>0;i--) {
			System.out.println("Ahora uno más grande:");
			int num2=lector.nextInt();
			
			if (num2<num1) {
				System.out.println(num2+" no es más grande que "+num1);
			}
			
			num2=num1;
			cont--;
		}

		lector.close();
	}

}
