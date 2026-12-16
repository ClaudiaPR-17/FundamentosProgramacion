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
		
		int cont=0;
		
		System.out.println("Cuantos valores va a introducir?");
		cont=lector.nextInt();
		
		//si es 0 o menos
		while(cont<=0) {
			System.out.println("Impossible!Vuelva a introducir el número de valores:");
			cont=lector.nextInt();
		}
		
		System.out.println("Escriba un número:");
		int num=lector.nextInt();
		cont --;
		
		for (int i=cont;i>0;i--) {
			System.out.println("Escriba un número mayor que "+num+":");
			int num2=lector.nextInt();
			
			//si el num no es mayor que el primero
			if(num>num2) {
				System.out.println(num2+" no es mayor que "+num+".");
				cont--;
			}else {
				cont--;
			}				
		}
		
		System.out.println("Gracias por su colaboracion.");
		
		lector.close();
	}

}
