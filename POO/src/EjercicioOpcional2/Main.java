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
		
		
		/*System.out.println("Escribe tu nombre y apellidos:");
		String nombre = lector.nextLine();
		System.out.println("Escribe tu edad:");
		int edad= lector.nextInt();
		lector.nextLine();
		System.out.println("Escribe tu sexo (H/M/O)");
		char sexo=lector.nextLine().charAt(0);
		System.out.println("Escribe tu peso:");
		double peso=lector.nextDouble();
		lector.nextLine();
		System.out.println("Escribe tu altura:");
		double altura=lector.nextDouble();*/
		
		
		
		Persona persona1=new Persona();
		System.out.println("Escribe tu nombre y apellidos:");
		persona1.setNombre(lector.nextLine());
		System.out.println("Escribe tu edad:");
		persona1.setEdad(lector.nextInt());
		lector.nextLine();
		System.out.println("Escribe tu sexo (H/M/O)");
		persona1.setSexo(lector.next().charAt(0));
		System.out.println("Escribe tu peso:");
		persona1.setPeso(lector.nextDouble());
		System.out.println("Escribe tu altura:");
		persona1.setAltura(lector.nextDouble());
		lector.nextLine();
		
		Persona persona2=new Persona();
		System.out.println("Escribe tu nombre y apellidos:");
		persona2.setNombre(lector.nextLine());
		System.out.println("Escribe tu edad:");
		persona2.setEdad(lector.nextInt());
		lector.nextLine();
		System.out.println("Escribe tu sexo (H/M/O)");
		persona2.setSexo(lector.next().charAt(0));
		
		
		
		Persona persona3=new Persona();
		persona3.setNombre("Frodo Baggins");
		persona3.setEdad(50);
		persona3.setSexo('H');
		persona3.setPeso(30.0);
		persona3.setAltura(1.07);
		
		
		
		System.out.println("-------------PERSONA 1---------------");
		System.out.println(persona1.toString());
		persona1.calcularIMC();
		persona1.mostrarIMC(persona1);
		persona1.esMayordeEdad();
		persona1.mostrarEdad();
		System.out.println("-------------PERSONA 2---------------");
		System.out.println(persona2.toString());
		persona2.calcularIMC();
		persona2.mostrarIMC(persona2);
		persona2.esMayordeEdad();
		persona2.mostrarEdad();
		System.out.println("-------------PERSONA 3---------------");
		System.out.println(persona3.toString());
		persona3.calcularIMC();
		persona3.mostrarIMC(persona3);
		persona3.esMayordeEdad();
		persona3.mostrarEdad();
		
		
		
		
		lector.close();

	}

}
