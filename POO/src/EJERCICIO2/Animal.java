package EJERCICIO2;

public class Animal {

	
	//propiedades
	
	private String especie;
	private String tipo;
	private String dieta;
	private String habitat;
	
	//constructor
	public Animal(String especie) {
		this.especie = especie; 
		}
	
	
	//getters:
	
	public String getEspecie() {
		return this.especie;
	}
	public String getTipo() {
		return this.tipo;
	}
	public String getDieta() {
		return this.dieta;
	}
	public String getHabitat() {
		return this.habitat;
	}
	
	//setters:
	public void setTipo(String tipo) {
		this.tipo=tipo;
	}
	public void setDieta(String dieta) {
		this.dieta=dieta;
	}
	public void setHabitat(String habitat) {
		this.habitat=habitat;
	}
	
	
	
	
	//métodos
	public void muestraDatos() {
		System.out.println("Animal:"+especie);
		System.out.println("Tipo:"+tipo);	
		System.out.println("Dieta:"+dieta);
		System.out.println("Hábitat:"+habitat);
		}
	
	
}
