package switchCase;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
Scanner lector=new Scanner(System.in);
		
		System.out.println("-------EJERCICIO 3---------");
		System.out.println("Con varias estructuras switch … case ver si un número es divisible por 2,3 o por 5");
		
		//Declaramos variables
		int num=0;
		System.out.println("Dime un numero:");
		num=lector.nextInt();
		
			switch (num%2) {
				case 0:
					System.out.println(num+" es divisible por 2.");
					break;
				default:
					System.out.println(num+" no es divisible por 2.");
					break;
			}
					
			switch (num%3) {
				case 0:
					System.out.println(num+" es divisible por 3.");
					break;
				default:
					System.out.println(num+" no es divisible por 3.");
					break;			
			}
			
			switch (num%5) {
			case 0:
				System.out.println(num+" es divisible por 5.");
				break;
			default:
				System.out.println(num+" no es divisible por 5.");
				break;			
		}
		
			lector.close();

	}

}
