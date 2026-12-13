package ifElse;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner (System.in);
		
		System.out.println("-------EJERCICIO 2---------");
		System.out.println("Comparar dos números y decir cuál es el mayor");
			//pedimos dos numeros al usuario:
			System.out.println("Dame el primer número:");
			int num1 = lector.nextInt();
			
			System.out.println("Dame el segundo número:");
			int num2 = lector.nextInt();
		
			/*//SI num1 es mayor que num2:
			if (num1 > num2) {
				System.out.println(num1+" es mayor que "+num2);
			}
			
			//SI num1 es menor que num2:
			if (num1 < num2) {
				System.out.println(num1+" es menor que "+num2);
			}
			
			//solo queda la posibilidad de que sean iguales:
			else {
				System.out.println(num1+" y "+num2+" son iguales");
			}*/
			
			//CCORRECCION:
			//vAMOS A USAR EL else-if:
			
			//si num1 es mayor que num 2:
			if (num1 > num2) {
				System.out.println(num1+" es mayor que "+num2);
			}else if(num1 < num2) {//si num1 es menor que num2
				System.out.println(num1+" es menor que "+num2);
			}else {
				System.out.println(num1+" y "+num2+" son iguales");
			}
lector.close();
	}

}
