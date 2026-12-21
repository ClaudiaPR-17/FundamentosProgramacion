package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida los coeficientes de una ecuación de primer grado (a x + b = 0) y escriba la solución.
		 */
		
		float a;
		float b;
		
		System.out.println("Escriba el valor del coeficiente a:");
		a=lector.nextFloat();
		
		System.out.println("Escriba el valor del coeficiente b:");
		b=lector.nextFloat();
		
		float x = -b/a;
		
		//System.out.println("(a x + b = 0)="+x);
		
		//si a es igual a 0, no tiene solucion
		if (a==0) {
			System.out.println("La ecuación no tiene solución.");
		}else if(a==0&&b==0) {
			System.out.println("Todos los números son solución.");
		}else {
			System.out.println("La ecuación tiene una solución:"+x);
		}
		
		lector.close();

	}

}
