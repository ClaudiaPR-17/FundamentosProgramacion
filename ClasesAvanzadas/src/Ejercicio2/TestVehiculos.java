package Ejercicio2;

public class TestVehiculos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Coche coche1=new Coche("Seat","Ibiza",180,5,5,"1234BCD");
		coche1.setCaballos(95);
		System.out.println("-------COCHE-------");
		System.out.println(coche1.mostrarDatos());
		System.out.println(coche1.moverse());
		System.out.println(coche1.tocarClaxon());
		coche1.mostrarCaballos();
		System.out.println("-------------------");
		
		Barco barco1 = new Barco("Bavaria", "Cruiser 37", 15, 8, 11.3, "Velero");
		System.out.println("-------BARCO-------");
		System.out.println(barco1.mostrarDatos());
		System.out.println(barco1.moverse());
		System.out.println(barco1.tocarClaxon());
		System.out.println(barco1.anclar());
		System.out.println("-------------------");
		
		Tren tren = new Tren("Renfe", "AVE S-103", 350, 404, 8, "Alta velocidad");
		System.out.println("-------TREN-------");
		System.out.println(tren.mostrarDatos());
		System.out.println(tren.moverse());
		System.out.println(tren.tocarClaxon());
		System.out.println(tren.calcularRuedas());
		System.out.println("-------------------");
		
		Avion avion = new Avion("Airbus", "A320", 871, 180, "Vueling", 12000, 2, 35.8);
		System.out.println("-------AVIÓN-------");
		System.out.println(avion.mostrarDatos());
		System.out.println(avion.moverse());
		System.out.println(avion.tocarClaxon());
		System.out.println("Motores por ala: " + avion.motoresPorAla());
		System.out.println("-------------------");
	}

}
