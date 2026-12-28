package Ejercicio2;

public class Barco extends Vehiculo {
	
	private double eslora;
	private String tipo;
	
	public Barco(String marca,String modelo,int velocidadMax, int capPasajeros,double eslora,String tipo) {
		super(marca,modelo,velocidadMax,capPasajeros);
		this.eslora=eslora;
		this.tipo=tipo;
	}
	
	public double getEslora() {
		return this.eslora;
	}
	public String getTipo() {
		return this.tipo;
	}
	
	public void setEslora(double eslora) {
		this.eslora=eslora;
	}
	public void setTipo(String tipo) {
		this.tipo=tipo;
	}
	
	@Override
	//metodo mostrarDatos:
	public String mostrarDatos() {
		return super.mostrarDatos()+" //Eslora:"+eslora+" //Tipo de barco:"+tipo;
	}
	
	//metodo moverse
	@Override
	public String moverse() {
		return "El " + getMarca() + " " + getModelo() + " zarpa";
	}
	
	//metodo tocarClaxon
	@Override
		public String tocarClaxon() {
			return "BUUUUUUU!";
		}
		
		public String anclar() {
		    return "El " + getMarca() + " " + getModelo() + " ha echado el ancla";
		}

}
