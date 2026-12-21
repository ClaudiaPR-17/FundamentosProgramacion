package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida la cantidad de números positivos que se tienen que escribir 
		 * y a continuación pida números hasta que se haya escrito la cantidad de números positivos indicada.
		 */
		
		int cont=0;
		int num;
		
		
		do{
			System.out.println("Escriba la cantidad de veces que quiere escribir números positivos:");
			cont=lector.nextInt();
			if(cont<=0) {
				System.out.println("El número de veces no puede ser 0 o menor que 0.");
				System.out.println("Inténtelo otra vez.");
			}
		}while (cont<=0);
		
		System.out.println("Escriba tantos números positivos como haya indicado:");
		while (cont>0) {
			num=lector.nextInt();
			if (num<0) {
				cont++;
			}
			cont--;
		}
		System.out.println("Fin de programa");
		
		
		lector.close();

	}

}
