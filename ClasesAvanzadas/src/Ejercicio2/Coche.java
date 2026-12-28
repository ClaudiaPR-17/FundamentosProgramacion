package Ejercicio2;

public class Coche extends Vehiculo{
	
	private int numeroPuertas;
	private String matricula;
	private int caballos;
	
	public Coche(String marca,String modelo,int velocidadMax, int capPasajeros, int numeroPuertas, String matricula) {
		super(marca,modelo,velocidadMax,capPasajeros);
		this.numeroPuertas=numeroPuertas;
		this.matricula=matricula;
	}
	
	//getters:
	public int getNumeroPuertas() {
		return this.numeroPuertas;
	}
	
	public String getMatricula() {
		return this.matricula;
	}
	
	public int getCaballos() {
		return this.caballos;
	}
	
	//setters:
	
	public void setNumeroPuertas(int numeroPuertas) {
		this.numeroPuertas=numeroPuertas;
	}
	public void setMatricula(String matricula) {
		this.matricula=matricula;
	}
	public void setCaballos(int caballos) {
		this.caballos=caballos;
	}
	
	
	
	//metodo aparcar
	public void mostrarCaballos() {
		System.out.println(caballos);
	}
	
	@Override
	//metodo mostrarDatos:
	public String mostrarDatos() {
		return super.mostrarDatos()+" //Numero puertas:"+numeroPuertas+" //Matricula:"+matricula+" //Caballos:"+caballos;
	}
	
	//metodo moverse
	@Override
	public String moverse() {
		return "El " + getMarca() + " " + getModelo() + " arranca";
	}
}
