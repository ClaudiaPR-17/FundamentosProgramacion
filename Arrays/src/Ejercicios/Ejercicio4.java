package Ejercicios;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * Crear un bloque de código que recorra los siguientes 
		 * arrays y me cree otro que contenga las componentes de 
		 * ambos dos. Los arrays son los siguientes:

			int[] array1 = new int[]{1,2,3,4,5};
			
			int[] array2 = new int[]{334,23,4}; El array resultado es el siguiente:
			
			int[] array3 = new int[]{1,2,3,4,5,334,23,4};
		 */
		
		int[] array1 = new int[]{1,2,3,4,5};
		
		int[] array2 = new int[]{334,23,4};
		
		int[] array3= new int[array1.length+array2.length];
		/*
		for(int i=0;i<array1.length;i++) {
			array3[i]= array1[i];
			System.out.println(array3[i]);
		}
		
		for (int i=0;i<array2.length;i++) {
			
		}*/
		/*
		 * // Copiar un array en otro

		System.arraycopy(numeros, 0, numeros2, 0, numeros.length);
		
		for(int i=0; i<numeros2.length; i++){  
		       System.out.print(numeros2[i] + " ");
		}
		
		System.out.println();
		 */
		//copiamos array1 en array3
		System.arraycopy(array1, 0, array3, 0, 5);
		//copiamos array2 en array 3:
		System.arraycopy(array2, 0, array3, 5, 3);
		
		for(int i=0; i<array3.length; i++){  
			 System.out.print(array3[i] + " ");
		}
		      
		
	}

}
