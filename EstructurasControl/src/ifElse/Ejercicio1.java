package ifElse;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner (System.in);
		
	System.out.println("-------EJERCICIO 1---------");
	System.out.println("Devolver si un numero es par o impar");
	
			//primero pedimos un numero al usuario
			System.out.println("Dame un número:");
			int num = lector.nextInt();
		
				//SI(if) el numero es par:
				if (num %2 == 0) {
					System.out.println("El número "+num+" es par.");
				}else {
					System.out.println("El número "+num+" es impar.");
				}
				lector.close();
	}

}
