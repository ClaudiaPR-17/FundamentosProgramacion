package ifElse;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner (System.in);

		System.out.println("-------EJERCICIO 6---------");
		System.out.println("Se va a subir el sueldo a los empleados de la siguiente manera: Los que cobren < 15000 se les aumenta el 15%\r\n"
					+ "Los que cobren >= 15000 aumento del 12%\r\n"
					+ "\r\n"
					+ "además:\r\n"
					+ "Si son mujeres tienen un 2% adicional\r\n"
					+ "Si tienen hijos tienen un 1% adicional por hijo\r\n"
					+ "\r\n"
					+ " ");	

			//primero declaramos las variables:
			float sueldoI=15000f;
			float porcentaje=0.15f;
			
			//vamos a ir sumando el porcentaje. Primero queremos saber el sueldo inicial, por lo tanto preguntamos:
			System.out.println("Indica tu sueldo anual:");
			sueldoI = lector.nextFloat();
			
			//si el sueldo es <15000:
				if(sueldoI<15000) {
					porcentaje=0.15f;
				}else{
					porcentaje=0.12f;
				}
			
			//Ahora le preguntamos por el sexo
			System.out.println("Indica si te identificas como hombre, mujer u otros:");
			String sexo = lector.next();
			
			//si es mujer sube un 2%
				if (sexo.equalsIgnoreCase("mujer")) {
					porcentaje=porcentaje+0.02f;
				}else{
					if (sexo.equalsIgnoreCase("hombre") || sexo.equalsIgnoreCase("otros")) {
						System.out.println("Tu porcentaje se queda igual");
					}else {
					System.out.println("Porfavor reinicia el programa. Tienes que escribir hombre,mujer u otros");
					}
				}
				
			//Para terminar, calculamos el aumento segun el numero de hijos
			System.out.println("Indica el número de hijos que tienes:");
			float hijos=lector.nextFloat();
			
				//si es 0:
				if(hijos==0) {
					System.out.println("no tienes más bonificación");
				}
				if(hijos>=1) {
					porcentaje=porcentaje+hijos/100;
				}
				
			//Ahora caslculamos como queda el sueldofinal
			System.out.println("Tu aumento es: "+porcentaje);
			float sueldoF=sueldoI*(1+porcentaje);
			System.out.println("Tu nuevo sueldo es de "+sueldoF+" al año.");
		
		lector.close();
		
	}

}
