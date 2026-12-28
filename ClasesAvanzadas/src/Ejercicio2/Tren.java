package Ejercicio2;

public class Tren extends Vehiculo {
	
	private int vagones;
	private String tipo;
	private static final int RUEDAS_POR_VAGON=8;
	
	public Tren (String marca,String modelo,int velocidadMax,int capPasajeros, int vagones,String tipo) {
		super(marca,modelo,velocidadMax,capPasajeros);
		this.vagones=vagones;
		this.tipo=tipo;
	}
	
	public int getVagones() {
		return this.vagones;
	}
	public String getTipo() {
		return this.tipo;
	}
	
	public void setVagones(int vagones) {
		this.vagones=vagones;
	}
	public void setTipo(String tipo) {
		this.tipo=tipo;
	}
	
	
	@Override
	//metodo mostrarDatos:
	public String mostrarDatos() {
		return super.mostrarDatos()+" //Vagones:"+vagones+" //Tipo de tren:"+tipo;
	}
	
	//metodo moverse
	@Override
	public String moverse() {
		return "El " + getMarca() + " " + getModelo() + " se pone en marcha";
	}
	
	//metodo tocarClaxon
	@Override
		public String tocarClaxon() {
			return "TXUUU TXUUUUUU!";
		}
		
		
	public String calcularRuedas() {
		return "El " + getMarca() + " " + getModelo()+" tiene " + (vagones*RUEDAS_POR_VAGON)+" ruedas.";
		
	}
	
	

}
