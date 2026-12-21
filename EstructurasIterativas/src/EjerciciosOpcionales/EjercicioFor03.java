package EjerciciosOpcionales;

import java.util.Scanner;

public class EjercicioFor03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pregunte cuántos números se van a introducir, 
		 * pida esos números, y muestre un mensaje cada vez que un número no sea mayor que el primero.
		 */
		
		System.out.println("MAYORES QUE EL PRIMERO");
		
		int cont;
		int num1;
		int num2;
		
		System.out.println("Cuantos valores va a introducir?");
		cont=lector.nextInt();
		
		while (cont<=0) {
			System.out.println("Imposible!");
			System.out.println("Cuantos valores va a introducir?");
			cont=lector.nextInt();
		}
		System.out.println("Escriba un número:");
		num1=lector.nextInt();
		cont--;
		
		for (int i=cont;i>0;i--) {
			System.out.println("Escriba un número:");
			num2=lector.nextInt();
			
			if(num1>num2) {
				System.out.println(num2+" no es más grande que "+num1+"!");
			}
			cont--;
		}
		
		System.out.println("Fin del programa");
		lector.close();

	}

}
