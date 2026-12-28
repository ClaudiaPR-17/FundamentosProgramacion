package Ejercicio2;

public class Avion extends Vehiculo {
	
	private String aerolinea;
	private int altMax;
	private int numMotores;
	private double envergadura;

	public Avion (String marca,String modelo,int velocidadMax,int capPasajeros, String aerolinea,int altMax,int numMotores,double envergadura) {
		super(marca,modelo,velocidadMax,capPasajeros);
		this.aerolinea=aerolinea;
		this.altMax=altMax;
		this.numMotores=numMotores;
		this.envergadura=envergadura;
	}
	
	public String getAerolinea() {
		return this.aerolinea;
	}
	public int getAltMax() {
		return this.altMax;
	}
	public int getNumMotores() {
		return this.numMotores;
	}
	public double getEnvergadura() {
		return this.envergadura;
	}
	
	public void setAerolinia(String aerolinea) {
		this.aerolinea=aerolinea;
	}
	public void setAltMax(int altMax) {
		this.altMax=altMax;
	}
	public void setNumMotores(int numMotores) {
		this.numMotores=numMotores;
	}
	public void setEnvergadura(double envergadura) {
		this.envergadura=envergadura;
	}
	
	

	@Override
	//metodo mostrarDatos:
	public String mostrarDatos() {
		return super.mostrarDatos()+" //Aerolinea:"+aerolinea+" //Altitud máxima:"+altMax+" //Número motores:"+numMotores+" //Envergadura:"+envergadura;
	}
	
	//metodo moverse
	@Override
	public String moverse() {
		return "El " + getMarca() + " " + getModelo() + " despega";
	}
	
	//metodo tocarClaxon
	@Override
		public String tocarClaxon() {
			return "FIUUUUM!";
		}
		
	public int motoresPorAla() {
		return numMotores/2;
	}
	
}
