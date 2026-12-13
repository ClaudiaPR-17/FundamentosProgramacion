package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida tres números y que escriba si son los tres iguales, si hay dos iguales o si son los tres distintos.
		 * Ejemplo de salida:

			COMPARADOR DE TRES NÚMEROS
			Escriba un número: 6
			Escriba otro número: 6
			Escriba otro número más: 6
			Ha escrito tres veces el mismo número.
			COMPARADOR DE TRES NÚMEROS
			Escriba un número: 6
			Escriba otro número: 6.5
			Escriba otro número más: 6
			Ha escrito uno de los números dos veces.
			COMPARADOR DE TRES NÚMEROS
			Escriba un número: 4.3
			Escriba otro número: 5.14
			Escriba otro número más: -6
			Los tres números que ha escrito son distintos.
		 */
		
		
		System.out.println("------------COMPARADOR DE NÚMEROS--------------");
	
		System.out.println("Escriba un número:");
		int num1=lector.nextInt();
		System.out.println("Ahora un segundo:");
		int num2=lector.nextInt();
		System.out.println("Ahora otro:");
		int num3=lector.nextInt();
		
		//si los tres numeros son distintos
		if (num1!=num2 && num2!=num3 && num1!=num3) {
			System.out.println("Los tres números son distintos");
		}else if (num1==num2 && num2==num3 && num3==num1){//si dos numeros son iguales
			System.out.println("Los tres números son iguales");
		}else if(num1==num2 || num2==num3 || num3==num1) {//si los tres numeros son iguales
			System.out.println("Dos números son iguales");
		}
		
		lector.close();
		
	}

}
