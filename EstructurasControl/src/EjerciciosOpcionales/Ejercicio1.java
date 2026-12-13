package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		/*
		 * PARTE 1
		 * Escriba un programa que pida primero un número par y luego un número impar (positivos o negativos). En caso de que uno o los dos valores no sea correcto, se mostrará un único aviso.

			Ejemplo de salida:

			PAR E IMPAR (1)
			Escriba un número par: -42
			Escriba un número impar: 55
			¡Gracias por su colaboración!
			PAR E IMPAR (1)
			Escriba un número par: 4
			Escriba un número impar: 4
			Uno o más de los valores que ha escrito no son correctos.
			Ejecute de nuevo el programa para volver a intentarlo.
			PAR E IMPAR (1)
			Escriba un número par: 9
			Escriba un número impar: 2
			Uno o más de los valores que ha escrito no son correctos.
			Ejecute de nuevo el programa para volver a intentarlo.
		 
		------------------------------------------------SOLUCIÓN-------------------------------------------------------------------
		System.out.println("-------------------NUMEROS PAR O IMPAR-------------------");
		//demanem els números
		System.out.println("Escriba un número par:");
		int par=lector.nextInt();
		
		System.out.println("Escriba un número impar:");
		int impar=lector.nextInt();
		
		//si uno de los valores no es correcto:
		if (par%2 !=0 || impar%2==0 ) {
			
			System.out.println("Uno o más de los valores que ha escrito no son correctos");
			System.out.println("Ejecute de nuevo el programa para volver a intentarlo.");
		}else {
			System.out.println("Gracias por su colaboración!");
		}
		-----------------------------------------------------------------------------------------------------------------------------
		*PARTE 2
		*
		*
		*Escriba un programa que pida primero un número par (positivo o negativo) y si el valor no es correcto, muestre un aviso. 
		*Si el valor es correcto, pedirá un número impar (positivo o negativo) y si el valor no es correcto, mostrará un aviso.

		Ejemplo de salida:

			PAR E IMPAR (2)
			Escriba un número par: 100
			Escriba un número impar: -1
			¡Gracias por su colaboración!
			PAR E IMPAR (2)
			Escriba un número par: 11
			No ha escrito un número par.
			Ejecute de nuevo el programa para volver a intentarlo.
			PAR E IMPAR (2)
			Escriba un número par: -8
			Escriba un número impar: 16
			No ha escrito un número impar.
			Ejecute de nuevo el programa para volver a intentarlo.
 
		------------------------------------------------SOLUCIÓN-------------------------------------------------------------------
		System.out.println("-------------------NUMEROS PAR O IMPAR-------------------");
		//demanem els números PAR:
		
		System.out.println("Escriba un número par:");
		int par=lector.nextInt();
		
		//si es par...
		if (par%2!=0) {
			System.out.println("No ha escrito un número par.");
			System.out.println("Ejecute de nuevo el programa para volver a intentarlo.");
		}else { //entonces podemos seguir
			System.out.println("Escriba un número impar:");
			int impar=lector.nextInt();
			//si es impar...
			if (impar%2==0) {
				System.out.println("No ha escrito un número impar.");
				System.out.println("Ejecute de nuevo el programa para volver a intentarlo.");
			}else {//...termina el programa
				if (par%2==0 && impar%2!=0) {
					System.out.println("Gracias por su colaboración!");
				}
			}
			
			
		}
		-----------------------------------------------------------------------------------------------------------------------------
		*PARTE 3
		*
		*
		*Escriba un programa que pida primero un número par y a continuación un numero impar (positivos o negativos). 
		*En caso de que uno o los dos valores no sean correctos, se mostrarán uno o dos avisos.

		Ejemplo de salida:

			PAR E IMPAR (3)
			Escriba un número par: -222
			Escriba un número impar: 49
			¡Gracias por su colaboración!
			PAR E IMPAR (3)
			Escriba un número par: 35
			Escriba un número impar: 53
			No ha escrito un número par.
			Ejecute de nuevo el programa para volver a intentarlo.
			PAR E IMPAR (3)
			Escriba un número par: 44
			Escriba un número impar: -12
			No ha escrito un número impar.
			Ejecute de nuevo el programa para volver a intentarlo.
			PAR E IMPAR (3)
			Escriba un número par: -7
			Escriba un número impar: 12
			No ha escrito un número par.
			No ha escrito un número impar.
			Ejecute de nuevo el programa para volver a intentarlo.
			------------------------------------------------SOLUCIÓN-------------------------------------------------------------------
			System.out.println("-------------------NUMEROS PAR O IMPAR-------------------");
		//ara hem de demanar primer tots els int:
		System.out.println("Escriba un número par:");
		int par=lector.nextInt();
		
		System.out.println("Escriba un número impar:");
		int impar=lector.nextInt();
		
		//si hay un numero incorrecto:
		if (par%2!=0||impar%2==0) {
			if (par%2!=0){//si par es incorrecto
				System.out.println(par+" no es un número par.");
			}
			if (impar%2==0){//si impar no es impar
				System.out.println(impar+" no es un número impar.");
			}
			System.out.println("Ejecute de nuevo el programa para volver a intentarlo.");
		}else {//si son correctos
			System.out.println("Gracias por su colaboración!");
		}
		
			-----------------------------------------------------------------------------------------------------------------------------
		*PARTE 4
		*
		*
	Escriba un programa que pida primero un número par y a continuación un numero impar (positivos o negativos). 
	En cada petición, si el valor no es correcto se mostrará un aviso.

	Ejemplo de salida:

	PAR E IMPAR (4)
	Escriba un número par: -222
	Escriba un número impar: 49
	¡Gracias por su colaboración!
	PAR E IMPAR (4)
	Escriba un número par: 35
	No ha escrito un número par.
	Escriba un número impar: 53
	Ejecute de nuevo el programa para volver a intentarlo.
	PAR E IMPAR (3)
	Escriba un número par: 44
	Escriba un número impar: -12
	No ha escrito un número impar.
	Ejecute de nuevo el programa para volver a intentarlo.
	PAR E IMPAR (3)
	Escriba un número par: -7
	No ha escrito un número par.
	Escriba un número impar: 12
	No ha escrito un número impar.
	Ejecute de nuevo el programa para volver a intentarlo.
		*/
		
		System.out.println("-------------------NUMEROS PAR O IMPAR-------------------");
		//ara hem de demanar primer tots els int:
		System.out.println("Escriba un número par:");
		int par=lector.nextInt();
		
		//si par es incorrecto
		if (par%2!=0){
			System.out.println(par+" no es un número par.");
			System.out.println("Ejecute de nuevo el programa para volver a intentarlo.");
		}else {
			System.out.println("Escriba un número impar:");
			int impar=lector.nextInt();
			//si no es correcto:
			if (impar%2==0){//si impar no es impar
				System.out.println(impar+" no es un número impar.");
				System.out.println("Ejecute de nuevo el programa para volver a intentarlo.");
			}else {
				System.out.println("Gracias por su colaboración!");
			}
		}
			
		lector.close();
		
		
	}

}
