package EJERCICIO2;

public class TestAnimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//he creado el tipo ahora tengo que asignarle un animal a cada uno generando tres objetos:
		
		Animal perro=new Animal("Perro");
		Animal pez=new Animal("Pez");
		Animal cocodrilo=new Animal("Cocodrilo");
		
		//modificamos las propiedades:
		//perro
		perro.setTipo("mamífero");
		perro.setDieta("Omnívoro");
		perro.setHabitat("terrestre");
		
		//pez:
		pez.setTipo("pez");
		pez.setDieta("herbívoro");
		pez.setHabitat("acuático");
		
		//cocodrilo:
		cocodrilo.setTipo("reptil");
		cocodrilo.setDieta("carnívoro");
		cocodrilo.setHabitat("terrestre y acuático");
		
		perro.muestraDatos();
		System.out.println("----------------------");
		pez.muestraDatos();
		System.out.println("----------------------");
		cocodrilo.muestraDatos();
		System.out.println("----------------------");
	}

}
