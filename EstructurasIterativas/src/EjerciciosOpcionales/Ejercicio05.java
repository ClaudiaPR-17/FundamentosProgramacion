package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida números mientras no se escriba un número negativo. 
		 * El programa terminará escribiendo la suma de los números introducidos.
		 */

		int cont=0;
		int num;
		
		do {
			System.out.println("Escriba un número:");
			num=lector.nextInt();
			
			if(num>=0) {
				cont++;
			}
					
		}while(num>=0);
		
		System.out.println("Ha escrito un número negativo.");
		System.out.println("Tiene un total de "+cont+" números positivos.");
		System.out.println("Fin del programa");
		
		lector.close();
	}

}
