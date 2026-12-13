package switchCase;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			Scanner lector = new Scanner (System.in);
			
			System.out.println("-------EJERCICIO 1---------");
			System.out.println("Con un número del 1 al 7 decir a que día de la semana corresponde");
			
			int numero=1;
			
			System.out.println("Dame un numero del 1 al 7:");
			numero=lector.nextInt();
			switch (numero) {
				case 1:
					System.out.println("Es lunes");
					break;
				case 2:
					System.out.println("Es martes");
					break;	
				case 3:
					System.out.println("Es miércoles");
					break;
				case 4:
					System.out.println("Es jueves");
					break;
				case 5:
					System.out.println("Es viernes");
					break;
				case 6:
					System.out.println("Es sábado");
					break;
				case 7:
					System.out.println("Es domingo");
					break;
				default:
					System.out.println("Necesito un número del 1 al 7");
					break;
			}
			
			
			lector.close();
			
	}

}
