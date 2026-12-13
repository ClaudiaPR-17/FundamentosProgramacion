package switchCase;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector=new Scanner(System.in);
		
		System.out.println("-------EJERCICIO 2---------");
		System.out.println("Con una nota calificarlo de suspenso, aprobado, …etc.");

		//declaramos variables:
		int nota = 0;
		
		//pedimos calificación;
		System.out.println("Dame tu calificación:");
		nota=lector.nextInt();
		
		//switch:
		switch (nota) {
			case 0:
			case 1:
			case 2:
			case 3:
			case 4:
				System.out.println("Suspenso");
				break;
			//como del 0 al 4 estan en el mismo grupo no ponemos las ordenes hasta el 4
			case 5:
			case 6:
				System.out.println("Suficiente");
				break;
			case 7:
			case 8:
				System.out.println("Notable");
				break;
			case 9:
				System.out.println("Excelente");		
				break;
			case 10:
				System.out.println("Excelente. Felicidades! Tienes matricula!");
				break;
			default:
				System.out.println("Escribe un número del 0 al 10");
		}
		lector.close();
	}

}
