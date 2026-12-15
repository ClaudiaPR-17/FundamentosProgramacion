package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pregunte primero si se quiere calcular el área de un triángulo o la de un círculo.
		 * Si se contesta que se quiere calcular el área de un triángulo (escribiendo T o t),
		 * el programa tiene que pedir entonces la base y la altura y escribir el área. Si se contesta que se quiere calcular el área de un círculo
		 * (escribiendo C o c), el programa tiene que pedir entonces el radio y escribir el área.
		 */
		
		String area;
		
		
		System.out.println("Quieres calcular el área de un triángulo o de un círculo?");
		do{
		System.out.println("Escribe T o t en caso de triángulo.");
		System.out.println("Escribe C o c en caso de círculo.");
		System.out.print("Responda aquí:");
		area=lector.next();
		
		//es una respuesta no válida
		
			
		}while (!area.equalsIgnoreCase("t")&&!area.equalsIgnoreCase("c"));
			
		
		
		// si la respuesta es t o T es triangulo
		if(area.equalsIgnoreCase("t")) {
			System.out.println("Cuaes la base del triangulo?");
			double base=lector.nextDouble();
			
			System.out.println("Ahora indicame la altura:");
			double altura=lector.nextDouble();
			
			//hacemos el cálculo:
			double resultado=base*altura;
			System.out.println("El área del triánmgulo es:"+resultado);
			
			
		}else if(area.equalsIgnoreCase("c")){//si es c es circulo
			
			System.out.println("Indicame el radio del círculo:");
			double radio=lector.nextDouble();
			
			double resultado=radio*radio;
			System.out.println("El área del círculo es:"+resultado);
			
			
		}
			
			
		
		
		
		lector.close();
	}

}
