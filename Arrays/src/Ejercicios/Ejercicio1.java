package Ejercicios;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * Crear un bloque de código que pinte las vocales y solo las vocales que existen en un array de caracteres. 
		 * El programa debe de ir comprobando, con un bucle, para determinar si cada carácter del array es o no una vocal.
		 */
		
	//creem índex;
		
		char[] letras=new char[10];
		
		letras [0]='a';
		letras [1]='h';
		letras [2]='d';
		letras [3]='o';
		letras [4]='k';
		letras [5]='l';
		letras [6]='l';
		letras [7]='u';
		letras [8]='i';
		letras [9]='f';
	
		//recorrem l'array
		for (int i=0;i<letras.length;i++) {
			char c=letras[i];
			char minuscula=Character.toLowerCase(c);
			//li demanem que només imprimeixi les vocals
			if (minuscula=='a'||minuscula=='e'||minuscula=='i'||minuscula=='o'||minuscula=='u') {
				System.out.println(c);
			}
			
		}
		
	}

}
