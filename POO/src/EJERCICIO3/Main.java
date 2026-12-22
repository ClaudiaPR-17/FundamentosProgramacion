package EJERCICIO3;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Areas rectangulo1 = new Areas ();
		Areas rectangulo2 = new Areas ();
		Areas circulo1 = new Areas ();
		Areas circulo2 = new Areas ();
		
		//modificamos propiedades:perro.setTipo("mamífero");
		
		//rectangulo1
		rectangulo1.setAlt(4);
		rectangulo1.setAmp(6.5);
		
		//rectangulo2
		rectangulo2.setAlt(9);
		rectangulo2.setAmp(3);
		
		//circulo1:
		circulo1.setRadio(4);
		
		//circulo2:
		circulo2.setRadio(20.07);
		
		
		//imprimimos:
		System.out.println("------------RECTANGULO 1--------------");
		rectangulo1.areaRectangulo();
		System.out.println("-----------------------------------------");
		
		System.out.println("------------RECTANGULO 2--------------");
		rectangulo2.areaRectangulo();
		System.out.println("-----------------------------------------");
		
		System.out.println("---------------CÍRCULO 1------------------");
		circulo1.areaCirculo();
		System.out.println("-----------------------------------------");
		
		System.out.println("---------------CÍRCULO 2------------------");
		circulo2.areaCirculo();
		System.out.println("-----------------------------------------");
		

	}

}
