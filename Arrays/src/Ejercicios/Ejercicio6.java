package Ejercicios;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Dado el siguiente array, crear un bloque de código que pinte, SOLO, las consonantes que existan en dicho array
		
		char[] letras = new char[]{'2','f','f','u','u','g','h','i','4'};
		
		/*//creo dos arrays para definir cuales son vocales y cuales numeros:
		char[]vocales=new char[]{'a','e','i','o','u'};
		char[]numeros=new char[] {'0','1','2','3','4','5','6','7','8','9'};
		//bucle FOR para recorrer letras:
		for (int i=0;i<letras.length;i++) {
			//vamos a recorrer tambien los otros dos bucles;
			int a=0;//declaro aqui los ints para poderlos usar mas tarde
			int b=0;
			for (a=0;a<vocales.length;a++) {
			}
			for (b=0;b<numeros.length;b++) {
			}
			//si en la casilla hay una consonante hay que imprimirla en pantalla
			if (letras[i]!=vocales[a]||letras[i]!=numeros[b]) {
				System.out.println(letras[i]);
			}	
		}
		*/
		
		//creo dos arrays para definir cuales son vocales y cuales numeros:
		char[]vocales=new char[]{'a','e','i','o','u'};
		char[]numeros=new char[] {'0','1','2','3','4','5','6','7','8','9'};
		
			for (int i=0;i<letras.length;i++) {
				//declaro booleans para definir si vocales y numeros es true o false
				boolean vocales0=false;
				boolean numeros0=false;
				
				int a;
				int b;
				//recorro las dos arrays excluyentes:
				for (a=0;a<vocales.length;a++) {
					//si i i a son iguales significa que es vocal
					if(letras[i]==vocales[a]) {
						vocales0=true;
					}
				}
				
				for (b=0;b<numeros.length;b++) {
					//si i es igual que b es un numero
					if(letras[i]==numeros[b]) {
						numeros0=true;
					}
					
				}
				
				if (!numeros0&&!vocales0) {
					System.out.println(letras[i]);
				}
				
			}
			
			
	}

}
