package Ejercicios;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * Dado los siguientes arrays, hacer un bloque de código que construya un array de la siguiente manera:

			char[] cars1 = new char[]{‘1′,’2′,’3′,’4′,’5′,’6’};
			
			char[] cars2 = new char[]{‘a’,’e’,’r’,’t’,’y’,’u’};
			El array resultado que se debe de construir es el siguiente:
			
			char[] result = new char[]{‘1′,’a’,’2′,’e’,’3′,’r’,’4′,’t’,’5′,’y’,’6′,’u’};
		 */
		
		char[] cars1 = new char[]{'1','2','3','4','5','6'};
		char[] cars2 = new char[]{'a','e','r','t','y','u'};
		char[] result= new char [cars1.length+cars2.length];
		
		int posicionArray1=0;
		int posicionArray2=0;
		int posicionArray3=0;
		
		while (posicionArray3<result.length) {//mientras la posicionArray3 sea inferior a la longitud de result:
			if (posicionArray1 < cars1.length) {//cuando la posicion array 1 sea inferior a cars 1
                result[posicionArray3] = cars1[posicionArray1];//añade una casilla de cars1 en result
                //subir posicion en Array1 y 3
                posicionArray1++;
                posicionArray3++;
            }
			
			if(posicionArray2<cars2.length) {
				result[posicionArray3]=cars2[posicionArray2];
				posicionArray2++;
				posicionArray3++;	
			}
		}
		
		for (char dato:result) {
			System.out.print(dato + " ");
		}
		
		 System.out.println();
		
	}

}
