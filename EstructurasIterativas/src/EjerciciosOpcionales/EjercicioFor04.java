package EjerciciosOpcionales;

import java.util.Scanner;

public class EjercicioFor04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * Escriba un programa que pregunte cuántos números se van a introducir, pida esos números,
		 * y muestre un mensaje cada vez que un número no sea mayor que el anterior.
		 */
		
		Scanner lector = new Scanner(System.in);

		System.out.println("MAYORES QUE EL ANTERIOR");
				
				/*ejercicio anterior (voy a hacer algo parecido pero rotando los numeros:
				 * int cont=0;
				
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
				
				System.out.println("Gracias por su colaboracion.");*/
		
		int cont=0;
		int num1;
		int num2;
		
		System.out.println("Cuantos valores va a introducir?");
		cont=lector.nextInt();
		
		//si es 0 o menos
		while(cont<=0) {
			System.out.println("Impossible!Vuelva a introducir el número de valores:");
			cont=lector.nextInt();
		}
		//escribimos el primer numero y restamos 1 a cont
		System.out.println("Escriba un número:");
		num1=lector.nextInt();
		cont --;
		
		//bucle for:
		for (int i=cont;i>0;i--) {
			System.out.println("Escriba un número mayor que "+num1+":");
			num2=lector.nextInt();
			//si num2 es más pequeño que num1:
			if(num2<num1) {
				System.out.println(num2+" no es mayor que "+num1+".");
			}
			
			num1=num2;
			cont--;
			
		}
		
		System.out.println("Gracias por su colaboracion.");
				lector.close();
	}

}
