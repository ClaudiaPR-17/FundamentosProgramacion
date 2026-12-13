package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		/*
		 * Escriba un programa que pida dos números enteros. 
		 * El programa pedirá de nuevo el segundo número mientras no sea mayor que el primero. 
		 * El programa terminará escribiendo los dos números.
		 */
		
		int num1;
		int num2;
		
		System.out.println("Escribe un número:");
		num1=lector.nextInt();
		
		do {
			System.out.println("Escribe un número mayor que "+num1+" :");
			num2=lector.nextInt();
			
			if (num1==num2) {
				System.out.println("Los dos números son iguales. Inténtalo de nuevo");
			} else if(num1>num2){
				System.out.println(num1+" es más grande que "+num2+" .Inténtalo de nuevo.");
			}
		}while (num1>=num2);
		
		System.out.println(num1+" es más pequeño que "+num2);
		System.out.println("-----FIN DE PROGRAMA-----");
		
		
		lector.close();
	}

}
