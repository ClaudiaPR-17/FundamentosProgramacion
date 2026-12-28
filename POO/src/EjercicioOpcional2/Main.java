package EjercicioOpcional2;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		/*
		 * Pide por teclado el nombre, la edad, sexo, peso y altura.
		Crea 3 objetos de la clase anterior, el primer objeto 
		obtendrá las anteriores variables pedidas por teclado,
		 el segundo objeto obtendrá todos los anteriores menos 
		 el peso y la altura y el último por defecto,
		  para este último utiliza los métodos set para darle a
		   los atributos un valor.
		   
		Para cada objeto, deberá comprobar si esta en su peso ideal,
		 tiene sobrepeso o por debajo de su peso ideal 
		 con un mensaje.
		Indicar para cada objeto si es mayor de edad.
		Por último, mostrar la información de cada objeto.
		Puedes usar métodos en la clase ejecutable,
		 para que os sea más fácil.
		 */
		 
		Persona persona1=new Persona();
		
		System.out.println("Escribe tu nombre y apellidos:");
		persona1.setNombre(lector.nextLine());
		
		System.out.println("Escribe tu edad:");
		persona1.setEdad(lector.nextInt());
		
		lector.close();

	}

}
