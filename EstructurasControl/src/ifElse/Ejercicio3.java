package ifElse;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner (System.in);
		
		System.out.println("-------EJERCICIO 3---------");
		System.out.println("Comparar tres números y decir cuál es el mayor");		
			//pedimos dos numeros al usuario:
				System.out.println("Dame el primer número:");
				int numero1 = lector.nextInt();
				
				System.out.println("Dame el segundo número:");
				int numero2 = lector.nextInt();
				
				System.out.println("Dame el tercer número:");
				int numero3 = lector.nextInt();
			
				//SI numero 1 es el mayor
				if (numero1 > numero2 && numero1 > numero3) {
					System.out.println(numero1+" es mayor que "+ numero2+ " y "+numero3+".");
				}else{//SI numero2 es el mayor
				
					if (numero2 > numero1 && numero2 > numero3) {
					System.out.println(numero2+" es mayor que "+ numero1+ " y "+numero3+".");
					}else {//SI numero3 es el mayor
				
						if (numero3 > numero1 && numero3 > numero2) {
						System.out.println(numero3+" es mayor que "+ numero1+ " y "+numero2+".");
						}else{//SI numero1 y 2 son iguales Y ADEMAS son mayores
				
							if (numero1 == numero2 && numero1>numero3) {
							System.out.println(numero1 + " es mayor que "+numero3);
							}else {//SI numero 1 y 3 son iguales Y ADEMAS mayores
				
								if (numero1 == numero3 && numero1>numero2) {
								System.out.println(numero1 + " es mayor que "+numero2);
								}else{//SI numero 2 y 3 son iguales Y ADEMAS mayores
									System.out.println(numero2 + " es mayor que "+numero1);
									}
									}
								}
							}
				
					}
		lector.close();
	}

}
