package EjerciciosOpcionales;

import java.util.Scanner;

public class EjercicioFor02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida un número entero mayor que cero y que escriba sus divisores.
		 */
		
		int num1;
		
		System.out.println("Escribe un número superior a 0:");
		num1=lector.nextInt();
		
		while(num1<=0) {
			System.out.println(num1+" no es más grande que 0. Inténtalo otra vez:");
			num1=lector.nextInt();
		}
		
		System.out.println("Los divisores de "+num1+" son:");
		
		for(int i=1;i<=num1;i++) {
			if(num1%i==0) {
				System.out.println(i);
			}
		}
		
		System.out.println("-----FIN DE PROGRAMA-----");
		lector.close();
		
	}

}
