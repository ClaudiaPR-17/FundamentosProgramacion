package Ejercicio2;

public class Vehiculo {
	
	// Crear la clase Vehiculo con las propiedades, métodos y constructores que creas conveniente.	
	
	
	private String marca;
	private String modelo;
	private int velocidadMax;
	private int capPasajeros;
	
	
	public Vehiculo (String marca,String modelo,int velocidadMax,int capPasajeros) {
		this.marca=marca;
		this.modelo=modelo;
		this.velocidadMax=velocidadMax;
		this.capPasajeros=capPasajeros;
	}
	
	//getters:
	public String getMarca() {
		return this.marca;
	}
	public String getModelo() {
		return this.modelo;
	}
	public int getVelocidadMax() {
		return this.velocidadMax;
	}
	public int getCapPasajeros() {
		return this.capPasajeros;
	}
	
	//setters:
	public void setMarca(String marca) {
		this.marca=marca;
	}
	public void setModelo(String modelo) {
		this.modelo=modelo;
	}
	public void setVelocidadMax(int velocidadMax) {
		this.velocidadMax=velocidadMax;
	}
	public void setCapPasajeros(int capPasajeros) {
		this.capPasajeros=capPasajeros;
	}
	
	
	//metodo mostrarDatos:
	public  String mostrarDatos() {
		return "Marca:"+marca+" //Modelo:"+modelo+" //Velocidad máxima:"+velocidadMax+" //Capacidad de pasajeros:"+capPasajeros;
	}
	
	//metodo tocarClaxon
	public String tocarClaxon() {
		return "PIP PIIIIIP!";
	}
	
	//metodo moverse 
	public String moverse() {
		return "El "+marca+" "+modelo+ " se mueve";
	}

}
